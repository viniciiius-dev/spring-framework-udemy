spring container
--create and manage objects (inversion of control)
--inject object's dependency (dependency injection)

types of injection types
--constructor (aggregation)
-- setter injection

use constructor for required dependencies, should be first choice, use setters for optional one.

@Component - marca uma classe como uma spring bean e deixa disponível para ser injetada como dependência.
uma spring bean é só uma classe gerenciada pelo Spring

Scanning: Spring scanneia as classes que tem anotações como @Component @Service @Repository e guarda elas no Spring Container para serem utilizadas na injeção de dependências.	

@SpringbootApplication contém 3 anotações 
--@ComponentScan = scaneia classes do package e subpackages recursivamente
--@Configuration = habilita capacidade de registrar beans extra com @Bean ou de importar outras classes de configuração
--@EnableAutoConfiguration = habilita suporte a auto configuração


bean scope
escopo default: singleton
prototype: cria nova instancia para cada request do container
request: escopado para um HTTP web request. só usado para apps web
session: escopado para uma HTTp web sesion. so usado para apps web
application: escopado em um webapp servletcontext. so usado para web apps
websocket: escopado em um websocket. só usado para web apps


hibernate utiliza jdbc no background para se comunicar com banco de dados

id generation strategies:
generationtype.auto = escolhe uma estrategia automaticamente
generationtype.identity = assign primary keys using database identity column
generationtype.sequency = escolhe primary keys usando uma sequencia de banco de dado
generationtype.table = assign primary keys usando uma tabela da banco de dados para ter exlusividade;
generationtype.uuid = primary key é um UUID, que garante exlusividade


spring.jpa.hibernate.ddl-auto=PROPERTY-VALUE
none: no action
create: database tables are dropped followed by database tables creation
create-drop: database tables are dropped followed by database tables creation. On application shutdown, drop the database tables
validate: validate the database table schema
update: update the database table schema

MIME Content type:
formato da mensagem basicamente
syntax basica: tipo/sub-tipo
ex: text/html, text/plain
    application/json, application/xml

Security:
Spring Security Servlet Filter: quando o spring security está no projeto, se o navegador tenta acessar qualquer página, primeiro ele passa por um filtro (security servlet filter) que verifica se ele está devidamente autorizado para acessar aquele recurso 

entity lifecycle: 
detach: not associated with hibernate session
merge: if instance is detached, merge will reattach it to session
persist: transition new instance to managed state. Next flush /commit will save in db
remove: transition managed entity to be removed. Next flush / commit will delete from db
Refresh: reload / synch object with data from db. prevents stale data

cascade type: 
persist: se a entidade for persistida / salvada, entidade relacionada tambem vai ser salva
remove: se entidade for removida / deletada, entidade relacionada tambem vai ser removida
refresh: se entidade for atualizada, entidade relacionada tambem vai ser
detach: se entidade for detach (não associada com sessão) a entidade relacionada tambem vai ser
merge: se a entidade for merged, a entidade relacionada tambem vai ser mesclada
all: tudo acima.

fetchtype:
eager: puxa todos os dados, incluindo entidades relacionada (ex: puxar um curso puxa os 500 estudantes que fazem ele tambem)
lazy: puxa só os dados solicitados.

bidirecional: as duas entidades tem a referencia para a outra no código (ex: variavel perfil na entidade usuário e variável usuario na entidade perfil)
unidirecional: apenas uma entidade do relacionamento tem referência para a outra.

OneToOne: unidirecional ou bidirecional, a chave estrangeira fica na entidade owner.
OneToMany: várias registros de uma entidade pode estar relacionada ao mesmo registro de uma outra entidade (ex: vários estudantes podem estar em um único curso). Normalmente o lado que contém (ou é "dono") da relação é o lado Many (no exemplo, estudante), sendo assim, a outra entidade utiliza "mappedBy" caso queira que a relação seja bidirecional.
No exemplo acima, a classe curso deveria utilizar @OneToMany, enquanto a estudante utiliza @ManyToOne.

ManyToMany: vários registros de uma entidade pode estar relacionada á vários registros de uma outra entidade.
