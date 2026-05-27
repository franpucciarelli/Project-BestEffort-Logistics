# Best Effort S.A. - Sistema de Despacho Logístico Optimizado

Un motor de gestión y distribución logística de alta eficiencia desarrollado en **Java**, diseñado para resolver problemas de asignación de traslados, priorización dinámica de despachos y cálculo de estadísticas 
financieras en tiempo real ($O(1)$) bajo estrictas restricciones de complejidad computacional.

El proyecto simula la operación de una empresa de logística que conecta diversas ciudades de la Provincia de Buenos Aires a través de una red modelada como un grafo completo.

---

## 🚀 Arquitectura y Decisiones de Diseño

El núcleo de este proyecto radica en el cumplimiento de exigentes restricciones temporales de la teoría de algoritmos, prohibiendo el uso de la biblioteca estándar de Java (`java.util.*`) con excepción de `ArrayList`. 
Toda la lógica de las estructuras de datos subyacentes fue diseñada e implementada desde cero.

### Estructuras de Datos Clave Implementadas:
* **Max-Heap Propio:** Utilizado para la operación de despacho más redituable, garantizando la extracción eficiente del traslado con mayor ganancia.
* **Min-Heap Propio (basado en Timestamps):** Utilizado para el despacho de pedidos más antiguos, evitando el fenómeno de **inanición (starvation)** en la cola de distribución.
* **Estructuras de Indexación Cruzada:** Implementación de referencias cruzadas entre arreglos de ciudades y nodos de los Heaps para permitir actualizaciones y eliminaciones bidireccionales en tiempo logarítmico.

---

## 📊 Tabla de Complejidades Temporales

A continuación se detallan las operaciones críticas implementadas del sistema, donde $|C|$ representa el conjunto de ciudades y $|T|$ el conjunto de traslados activos:

| Operación | Descripción | Complejidad Requerida y Lograda |
| :--- | :--- | :--- |
| `nuevoSistema` | Inicializa el sistema con la configuración de ciudades y traslados base. | $O(\|C\| + \|T\|)$ |
| `registrarTraslados` | Incorpora en lote nuevos traslados al sistema en tiempo logarítmico. | $O(\|traslados\| \cdot \log(\|T\|))$ |
| `despacharMasRituables` | Despacha y elimina los $n$ traslados con mayor ganancia económica. | $O(n \cdot (\log(\|T\|) + \log(\|C\|)))$ |
| `despacharMasAntiguos` | Despacha y elimina los $n$ traslados con más tiempo en espera. | $O(n \cdot \log(\|T\|) + \log(\|C\|))$ |
| `ciudadConMayorSuperavit` | Consulta inmediata de la ciudad con mejor balance contable. | $O(1)$ |
| `ciudadesConMayorGanancia` | Retorna las ciudades con mayores ingresos acumulados. | $O(1)$ |
| `ciudadesConMayorPerdida` | Retorna las ciudades con mayores pérdidas acumuladas (destinos). | $O(1)$ |
| `gananciaPromedioPorTraslado`| Retorna la ganancia promedio global de los traslados procesados. | $O(1)$ |

*Nota: Lograr consultas estadísticas en tiempo constante $O(1)$ requirió una estrategia de **cómputo incremental (precomputación)**, actualizando los balances de las ciudades dinámicamente en cada despacho, en lugar de recorrer las estructuras ante cada consulta.*

---

## 🛠️ Restricciones Técnicas del Proyecto

* **Sin Bibliotecas Estándar:** Prohibido el uso de colecciones nativas de Java como `HashMap`, `PriorityQueue` o `TreeSet`.
* **Memoria e Inserciones:** Uso de `ArrayList` bajo la premisa de costo de inserción amortizado $O(1)$ para la manipulación de arreglos redimensionables internos.
* **Robustez:** Inclusión de una suite integral de pruebas unitarias (`JUnit`) para asegurar la consistencia del estado frente a despachos masivos concurrentes.

---

## 📝 Nota Académica y Coautoría

Este proyecto fue desarrollado originalmente en el marco académico de la materia *Algoritmos y Estructuras de Datos* de la Facultad de Ciencias Exactas y Naturales - UBA. 
Se migró a este repositorio individual con fines de optimización de código, ordenamiento de arquitectura y presentación de portafolio profesional. 

Coautores originales del prototipo aprobado en la materia: Iñaki Frutos, Ignacio Berney, Juan Di Scala.