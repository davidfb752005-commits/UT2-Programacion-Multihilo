# Guía para la memoria técnica

Nombre de entrega: `DAM2A-UD02-Apellidos_Nombre.pdf`. Incluir portada con módulo, UT2, apellidos, nombre, número de PC y fecha; encabezado con nombre y paginación.

Para cada ejercicio explicar por separado: (1) ubicación precisa de las secciones críticas; (2) mecanismos de sincronización empleados; (3) problemas sin sincronización o con sincronización incorrecta. Añadir trazas reales obtenidas al ejecutar versiones sin sincronizar y corregidas; no inventar resultados.

## Ej. 1 - Condición de carrera
El recurso compartido es `Contador.valor`. La lectura, incremento y escritura sin sincronizar no son atómicos y pueden perder actualizaciones. Comparar método synchronized con bloque synchronized: ambos usan el mismo monitor; el método encapsula la exclusión, el bloque permite delimitar la región crítica. El valor exacto del fallo varía entre ejecuciones.

## Ej. 2 - Aguas Claras
El monitor `Puente` protege cada cruce completo y el monitor `Excavadora` cada carga. Son recursos independientes: no mantener el monitor del puente durante la carga. Al agotarse el tiempo no se inician nuevos viajes; los hilos terminan el viaje en curso y el principal los espera con join(). Revisar que las diez fases y sus textos coincidan literalmente con el enunciado.

## Ej. 3 - Transferencias
La comprobación de saldo, retirada y abono constituyen una operación compuesta y deben quedar dentro de ambos monitores. Todas las transferencias bloquean primero la cuenta cuyo IBAN es menor y después la otra. Un orden global evita que dos hilos bloqueen A y B en orden inverso. Sin atomicidad compuesta podrían producirse saldos incoherentes.

## Ej. 4 - Encuestas
El recurso compartido encapsula dos arrays. El monitor de zonas protege el contador por zona y el monitor de respuestas protege el contador por opción. Los cerrojos independientes permiten más concurrencia que uno global. Tras los 20 join(), verificar que TOTAL ZONAS y TOTAL RESPUESTAS coinciden.

## Pendiente antes de entregar
Ejecutar los cuatro programas, conservar capturas/salidas reales, realizar las pruebas sin sincronización exigidas por la rúbrica, completar la memoria PDF con datos personales y comprobar los JAR y lanzadores en el equipo de entrega.
