 Sistema de Gestión de Fuerza Comercial
Proyecto desarrollado en contexto profesional

 Resumen
Herramienta interna para administrar la estructura de fuerza comercial, compuesta por supervisores y asesores. Permite gestionar altas, salidas y movimientos de personal, consultar la estructura vigente y generar reportes operativos.

 Funcionalidades
- Altas de asesores: registro a partir de una estructura existente, conservando la asignación organizacional pertinente.
- Salidas de asesores: desactivación de registros y del usuario asociado según las reglas operativas.
- Movimientos de supervisores: reasignación de equipos, administración de responsables y tratamiento de casos de ausencia o equipos sin responsable.
- Consulta de contratos: visualización de información relacionada en modo de solo lectura; la herramienta no modifica ventas ni contratos.
- Reportería: consulta filtrable de asesores activos y exportación de resultados a Excel.
- Control de acceso: perfiles de administrador y operador, autorización aplicada también en el servidor, bloqueo temporal tras intentos fallidos y gestión de sesión.
- Trazabilidad: bitácoras de accesos y operaciones con usuario de la aplicación y metadatos de conexión.
- Validación previa: vista previa de cambios y confirmación explícita antes de persistir operaciones.

 Tecnologías y componentes
- PowerShell 5.1 para el servidor local y la lógica de integración.
- SQL Server y scripts SQL para consultas y operaciones de datos.
- Interfaz web local servida en `localhost`.
- Archivos JSON para configuración de perfiles de la aplicación y archivos de auditoría CSV.
- Integración con autenticación de Windows para conectividad a SQL Server.

 Enfoque técnico
La solución separa la autenticación de la herramienta de la identidad de conexión a SQL Server, aplica permisos por rol en servidor, distingue operaciones de escritura de consultas de solo lectura y registra auditoría operativa. Los cambios de estructura se ejecutan mediante flujos de validación y confirmación.

 Resultado / valor
Centraliza tareas de mantenimiento de la fuerza comercial, reduce pasos manuales, facilita la consulta de estructura y movimientos y mejora la trazabilidad de las operaciones.

## Nota de confidencialidad
Esta ficha es una descripción de portafolio, no documentación de instalación del sistema interno. No publicar scripts, nombres de usuarios, credenciales, hashes, configuración de red, nombres de servidores, datos personales, esquemas privados ni detalles que permitan acceder a sistemas de la organización. Antes de hacer pública cualquier información, confirmar autorización y revisar las políticas de confidencialidad. Los detalles se han generalizado deliberadamente.
