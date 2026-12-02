// Exporta os diagramas .puml para PNG e SVG usando o servidor publico do PlantUML.
// Uso: node exportar.mjs
// Requer apenas Node (usa zlib nativo e fetch global).
import { readFileSync, writeFileSync, mkdirSync, readdirSync } from 'node:fs'
import { deflateRawSync } from 'node:zlib'
import { dirname, join } from 'node:path'
import { fileURLToPath } from 'node:url'

const __dirname = dirname(fileURLToPath(import.meta.url))
const SERVER = 'https://www.plantuml.com/plantuml'

// Alfabeto proprio do PlantUML (base64-like).
const ALFABETO = '0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_'

function encode6(b) {
  return b < 64 ? ALFABETO[b] : '?'
}

function append3(b1, b2, b3) {
  const c1 = b1 >> 2
  const c2 = ((b1 & 0x3) << 4) | (b2 >> 4)
  const c3 = ((b2 & 0xf) << 2) | (b3 >> 6)
  const c4 = b3 & 0x3f
  return encode6(c1) + encode6(c2) + encode6(c3) + encode6(c4)
}

function encodePlantuml(texto) {
  const comprimido = deflateRawSync(Buffer.from(texto, 'utf8'), { level: 9 })
  let r = ''
  for (let i = 0; i < comprimido.length; i += 3) {
    if (i + 2 === comprimido.length) r += append3(comprimido[i], comprimido[i + 1], 0)
    else if (i + 1 === comprimido.length) r += append3(comprimido[i], 0, 0)
    else r += append3(comprimido[i], comprimido[i + 1], comprimido[i + 2])
  }
  return r
}

async function baixar(url, destino) {
  const resp = await fetch(url)
  if (!resp.ok) throw new Error(`HTTP ${resp.status} ao baixar ${url}`)
  const buf = Buffer.from(await resp.arrayBuffer())
  writeFileSync(destino, buf)
}

async function main() {
  const imgDir = join(__dirname, 'img')
  mkdirSync(imgDir, { recursive: true })

  const arquivos = readdirSync(__dirname).filter((f) => f.endsWith('.puml'))
  if (arquivos.length === 0) {
    console.log('Nenhum arquivo .puml encontrado.')
    return
  }

  for (const arquivo of arquivos) {
    const nome = arquivo.replace(/\.puml$/, '')
    const texto = readFileSync(join(__dirname, arquivo), 'utf8')
    const encoded = encodePlantuml(texto)

    try {
      await baixar(`${SERVER}/png/${encoded}`, join(imgDir, `${nome}.png`))
      await baixar(`${SERVER}/svg/${encoded}`, join(imgDir, `${nome}.svg`))
      console.log(`OK: ${nome}.png e ${nome}.svg`)
    } catch (e) {
      console.error(`FALHA ao exportar ${nome}: ${e.message}`)
    }
  }
}

main()
