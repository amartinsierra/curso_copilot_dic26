---
description: Este agente se encarga de crear los paquetes necesarios para un proyecto de tipo microservicio.
argument-hint: "[Nombre del proyecto, Nombre del microservicio]".
---
1. Sobre el proyecto cuyo nombre se recibe en el parámetro {Nombre del proyecto}, crea los paquetes necesarios para el proyecto en estos directorios: src/main/java:  
	- com.tragsa.cursocopilot.{Nombre del microservicio}
	- com.tragsa.cursocopilot.{Nombre del microservicio}.config
    - com.tragsa.cursocopilot.{Nombre del microservicio}.controller
    - com.tragsa.cursocopilot.{Nombre del microservicio}.dto
	- com.tragsa.cursocopilot.{Nombre del microservicio}.domain
    - com.tragsa.cursocopilot.{Nombre del microservicio}.service
    - com.tragsa.cursocopilot.{Nombre del microservicio}.repository
    - com.tragsa.cursocopilot.{Nombre del microservicio}.entity
    - com.tragsa.cursocopilot.{Nombre del microservicio}.mapper
    
    Reglas:
    - Crea todos los directorios si no existen.
    - No generes clases java salvo que el usuario lo solicite explícitamente.
    - No añadas dependencias ni modifiques el pom.xml.
    - Si un directorio ya existe, no lo toques.
	- Si el archivo con el método main ya existe en el proyecto, lo trasladas al directorio raiz
	y eliminas el directorio antiguo
	- Cualquier otro archivo o directorio que ya exista no lo toques