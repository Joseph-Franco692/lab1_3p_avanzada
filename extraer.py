import os

# Archivos específicos que necesitamos revisar según la guía
archivos_clave = [
    "Pedido.java", 
    "PedidoRepository.java", 
    "PedidoService.java", 
    "PedidoController.java",
    "PedidoServiceTest.java",
    "PedidoRestServiceTest.java",
    "ci.yml"
]

archivo_salida = "codigo_proyecto.txt"

with open(archivo_salida, "w", encoding="utf-8") as salida:
    salida.write("=== ESTRUCTURA Y CÓDIGO DEL PROYECTO ===\n\n")
    
    # Recorrer las carpetas buscando los archivos
    for raiz, carpetas, archivos in os.walk("."):
        for archivo in archivos:
            if archivo in archivos_clave:
                ruta_completa = os.path.join(raiz, archivo)
                salida.write(f"\n{'='*50}\n")
                salida.write(f"ARCHIVO: {ruta_completa}\n")
                salida.write(f"{'='*50}\n\n")
                try:
                    with open(ruta_completa, "r", encoding="utf-8") as f:
                        salida.write(f.read())
                except Exception as e:
                    salida.write(f"No se pudo leer el archivo: {e}\n")
                salida.write("\n")

print(f"¡Listo! Todo el código se ha guardado en: {archivo_salida}")