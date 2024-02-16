/*
 * B2B Partner Swagger
 * # Notas de Release  * **1.1.0 (13/10/2021)**   - Endpoint modificados:      /v1/query-util/disconnect-motive:     Se añade la información de los Submotivos dentro de cada motivo.          /v1/accounts/{id}/consumption-limit:     Corrección de códigos de retorno           /v2/login-api:     Mejoras de seguridad          /api/v1/assets:     Se puede filtrar por número de teléfono aunque la fecha de activación sea mayor a 6 meses          /api/v2/assets:     Se puede filtrar por número de teléfono aunque la fecha de activación sea mayor a 6 meses          /v1/accounts/port-out:     Se añade información de los estados sobre filtro de estado de la petición.        - Endpoints actualizados:      /api/v2/assets/_*_/disconnect:     Se añade la selección del Submotivo para solicitar la baja de la línea.      /api/v2/assets/_*_/history:     Se modifica la respuesta con los nuevos campos solicitados                * **1.0.0 (08/04/2021)**   - Actualizada la versión del swagger a [openapi 3.0.0](https://app.swaggerhub.com/help/tutorials/openapi-3-tutorial).      - Actualizada Autorización de endpoints, afecta al swagger:     - Elección de servidor o entorno.     - Autorización de endpoints en el swagger, ver botón Authorize. Información apiKey, permitirá autorizar todos los endpoint del swagger en un solo paso:       - `Bearer <sessionId>`.          - **Actualizado Content-type de todos los endpoint generando nueva versión:**     - Actualizado `content-type: application/octestream` a `content-type: application/json`        - Endpoint añadidos:     - /v1/cases/{id}/comments      - /v1/cases/{id}/attachments     - v1/cases/{id}/history     - /v1/cases/{id} PATCH      - Endpoint modificados:     - /v1/assets/{id}/history:          - Eliminados los campos idAdjunto y urlAdjunto.     - /v2/order-items/{id}:         - Añadidos los campos motivoCancelacion y subMotivoCancelacion.         - Nuevo campo en la respuesta retryParameters con el valor de los parámetros  configurables en los reintentos.         - Añadidos los campos noRetorno y fechaPortabilidad.     - /v1/order-items:         - Nuevo campo en la respuesta retryParameters con el valor de los parámetros  configurables en los reintentos.         - Añadidos los campos noRetorno y fechaPortabilidad.     - /v1/order-items/{id}/retry:         - Modificación para que reciba como un array con los parámetros que se quieren reintentar. Los parámetros serán los mismos que los devueltos para la orden.     - /v2/assets/{id}/change-sim:         - Se añade document como campo requerido para solicitud de sim     - /v2/assets:         - Se modifican los valores posibles para filtrar por el parámetro Status     - /v1/assets/{id}/barrings:         - Se modifica el tratamiento de la respuesta para los parámetros outboundSMSs y inboundSMSs.     - /v1/accounts/{id}/order-items:         - Añadidos los campos noRetorno y fechaPortabilidad.     - /v1/cases/{id}:         - Se añade la información de los comentarios, los adjuntos y el histórico relacionados al caso.     - /v1/accounts/{id}/cases         - Se añade la información de los comentarios, los adjuntos y el histórico relacionados al caso.     - /v1/cases         - Se añade la información de los comentarios, los adjuntos y el histórico relacionados al caso.     - /v1/accounts/{id}/order-items         - Se añade información relativa a Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados, productId, ProductRelation     - /v1/order-items         - Se añade información relativa a Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados, productId, ProductRelation     - /v2/order-items/id         - Se añade información relativa a Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados, productId, ProductRelation.     - /v1/accounts/{id}/asset         - Se añade información relativa a Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados,fecha portabilidad y fecha de última modificacion.      - /v2/asset         - Se añade información de fecha portabilidad y fecha de última modificación.     - /v2/asset/{id}         - Se añade información de fecha portabilidad y fecha de última modificación.     - /v2/login-api         - Endpoint actualizado a la versión 2     - /v1/order-items             - Nuevo campo en la respuesta transationId     - /v2/order-items/{id}            - Nuevo campo en la respuesta transationId     - /v1/accounts/{id}/order-items           - Nuevo campo en la respuesta transationId            * **0.1.2 (25/02/2021)**     - Endpoint actualizados:       - /v0/assets/{id}/network-status:         - Se actualiza la respuesta del endpoint, se añade la respuesta correcta          * **0.1.1 (19/01/2021)**     - Endpoint actualizados:       - /v0/cases:         - Se añade billingCode como campo requerido para el alta de Reclamaciones e Incidencias.                  * **0.1.0 (11/12/2020)**   - Añadido apartados de Notas de Release, Compatibilidad, Entornos y Soporte en Información general.      - Añadido link de documentación de Solicitud de Cambio de SIM en el apartado de Información Importante.             - Endpoint añadidos:       - /v0/accounts/fav-code       - /v0/accounts/{id}/consumption-limit       - /v0/accounts/{id}/invoices          - Endpoint actualizados a v1:       - /v1/query-util/catalog        - /v1/assets       - /v1/assets/{id}       - /v1/assets/{id}/change-sim       - /v1/login-api       - /v1/accounts       - /v1/order-items/{id}       - /v1/assets/{id}/consumption       - /v1/query-util/catalog          - Endpoint actualizados:       - /v0/order-items       - /v0/assets/{id}/change-asset       - /v1/assets       - /v1/assets/{id}             - Actualizado error response para los siguientes endpoint:       - /v0/accounts/{id}/order-items       - /v0/assets/{id}/change-asset       - /v0/accounts/port-out          - Añadido schema responses 201, petición realizada correctamente. Endpoint actualizados:       - /v0/order-items/{id}/cancel       - /v0/order-items/{id}/retry       - /v0/assets/{id}/barrings       - /v0/assets/{id}/consumption-profile       - /v0/assets/{id}/call-forwarding                - Añadido Id de Producto en consulta de activos (assets) de un CableOperador así como en consulta de un activo por id de activo.      - Añadido en login, el código de facturación devuelve si está o no marcado como favorito.      - Añadido descripción \"Como probar este endpoint\" en aquellos endpoint que necesitan de condiciones especiales para ser probados.      - Añadidos los posibles valores que puede tomar el campo status de order-items.      - Añadidos campos movil, fax y código externo; añadido filtro por número de documento en la consulta de cuentas.      - Añadido método patch para la modificación de datos de cuenta.      - Añadido método para consulta de Facturas de la cuenta indicada filtrada por mes      - Añadido campo errorDescription con la descripción de estado de la orden y se incluye nuevo array con datos de los atributos de la tarifa Fecha_planificada_de_solicitud_de_portabilidad y Fecha_planificada_de_entrega      - Añadido nuevo filtro \"estado\" en los endpoint de consulta de ordenes y activos de un Caleoperador      - Cambio de la estructura de salida de datos en el endpoint de Consultar consumos      - Añadido campo de entrada ExecuteDate en la solicitud de modificación de un activo      - Añadido campo de salida linkCO con las condiciones legales de los productos en la consulta de catálogo      - Corregido: doble listado información precio en consulta de catálogo      - Añadidos campos en listado de Activo y detalle de Activo , Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados       - Corregido: modificado el cuertpo de la petición en la llamada del endpoint /v1/accounts/fav-code     * **0.0.2 (17 Julio 2020)**   - Actualizados links de códigos de Provincia, C. Autonoma, País, Tipo de Documento, Tipo de vía.  * **0.0.1 (19 Mayo 2020)**   - Versión inicial.    ## Releases y Compatibilidad  El API RESTful adopta la siguiente __Semántica de Versiones 2.0.0__ para cada Release, cada nueva  versión del API incrementa el número de versión con el siguiente formato:  ```  {MAJOR}.{MINOR}.{PATCH}  ```   1. `{MAJOR}` introduce cambios de API incompatibles con el `{MAJOR}` anterior y también pone `{MINOR}` a `0`,  2. `{MINOR}` introduce nuevas funcionalidades o información que son compatibles con la version anterior también pone `{PATCH}` a `0`,   3. `{PATCH}` introduce correcciones de errores y se mantiene compatible con la versión anterior.   Las versiones preliminares o borradores, cuando se proporcionan, son inestables y pueden no proporcionar la compatibilidad prevista con la especificación en estado de borrador.  Como nota, la API RESTful de la versión 2.X.X es incompatible con las versiones 1.X.X.  Como norma general, cuando una nueva versión de un endpoint es lanzada, la convivencia con la versión anterior del endpoint será de `tres meses`, posteriormente dejará de ser invocable.  A pesar de la compatibilidad retroactiva en las versiones {MINOR} o {PATCH}, los consumidores de la API son los más indicados para evaluar y determinar que su implementación no interrumpe los requisitos de uso.     # Entornos   El API RESTful esta provisto de entornos de testing y de producción.   La metodología utilizada por los URL de los puntos finales de la API tiene el siguiente formato:   ```  https://{ENV_DOMAIN_NAME}/{CONTEXT}/{VERSION}/{RESOURCE}  ```   * `{ENV_DOMAIN_NAME}` indica los nombres de dominio de la API:   * `mydomain.force.com`, following  * `/{CONTEXT}`, indica el contexto de la llamada API = `/cableOperadores/services/apexrest/api`  * `/{VERSION}` indica el número de versión del endpoint = `/v3`  * `/{RESOURCE}` indica el nombre de recurso de la API.  Cualquier parámetro de consulta adicional se añade según sea necesario.   ## Entornos Disponibles    ### 1. Entorno Sandbox  El entorno de sandbox se utiliza para pruebas despues de desarrollar tomando como referencia el swagger \"mockeado\".  #### Nota:   - Nombre Dominio: `sandbox-domain.force.com`   - El token de autorización de acceso Bearer **es necesario** en la API.   ### 2. Production Environment  El entorno de producción es el entorno real con plena seguridad medidas y datos en vivo.  #### Nota:   - Nombre Dominio: `prod-domain.force.com`   - El token de autorización de acceso Bearer **es necesario** en la API.     # HTTPs Requests habituales   - `POST` - Crear un recurso.   - `PATCH` - Actualizar un recurso.   - `GET` - Recuperar un recurso o lista de recursos.   # Server Responses habituales   [Server Responses](https://developer.mozilla.org/en-US/docs/Web/HTTP/Status)   - 200 `OK` - La petición fue correcta (algunas llamadas API calls pueden retornar  201 en su lugar)   - 201 `Created` - La petición fue correcta y el recurso fue creado   - 202 `Accepted` - Petición aceptada   - 400 `Invalid Request` - La solicitud no pudo entenderse debido a que no era válida formato, entrada inválida o falta de los parámetros requeridos   - 401 `Unauthorized` - La petición requiere autorización, autenticación no proporcionada o ha fallado   - 403 `Forbidden` - El usuario no está activado o no tiene permisos para operación solicitada (algunas llamadas a la API pueden devolver 401 en su lugar)   - 404 `Not Found` - El recurso no existe o no es visible para el usuario   - 405 `Method Not Allowed` - El método solicitado no está soportado para el recurso específico   - 500 `Server Error` - Error inesperado. Contacte con soporte   - 503 `Service Unavailable` - El servicio no está disponible actualmente  - `MUTUAL_AUTHENTICATION_FAILED`- Si se realiza una llamada de inicio de sesión desde la API para un usuario con una contraseña caducada o temporal, las llamadas subsiguientes de la API a los métodos personalizados del servicio web Apex REST no se admiten y dan lugar al error **MUTUAL_AUTHENTICATION_FAILED**. Reinicie la contraseña del usuario y haga login con la contraseña no expirada para poder recuperar un id de sesión correcto     # Información Importante      * [**Códigos de Provincia**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0S/MOr6_eE4OdJFJxAHYU2LaOT6Fcv3OVp.wO4iw7h9zDo) Esta información se utiliza en la creación de clientes, contactos.   * [**Códigos de Comunidad Autónoma**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0T/KBzalBWdoM0i7c2VvD8snpASuSTT1lCew_9e1zuGFfQ) Esta información se utiliza en la creación de clientes, contactos.   * [**Códigos de País**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0L/l9rckA6dXGJm3zcCrnh0hqwZ6AarVcNSNqSF61zkSWw) Esta información se utiliza en la creación de clientes, contactos.   * [**Códigos para Tipo de Documento**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0Q/SBLUoL7oRvY.9JCBq07k93ROudfy3gAcErE0zNe9fy0) Esta información se utiliza en la creación de clientes, contactos.   * [**Códigos para Tipo de Vía**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0R/V4QxbHlAkfGfV4nVjUOOaqi3o_ZlEkE5QjCMW5ZU8CQ) Esta información se utiliza en la creación de clientes, contactos.   * [**Solicitud Cambio de SIM**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001W5WT/91WG4vHDOj9nvDRIWJlZbOAdgxxvIx5haMpfBc_RB2s) Documento necesario para la solicitud de reemplazo de SIM.  * [**Casos Reclamaciones Facturación**](https://mcusercontent.com/bbae14a9273e409eff9d087a4/files/b8acd858-cd8a-4710-b1b3-ef84313d2c16/CableM%C3%B3vil_Plantilla_reclamaciones_Facturaci%C3%B3n_PROTEGIDO.01.xlsx) Documento necesario para los casos de reclamación facturación. # Soporte    Soporte Cablemovil, contacto: [apicommunity@cablemovil.es](mailto:apicommunity@cablemovil.es) 
 *
 * OpenAPI spec version: 1.1.0
 * 
 *
 * NOTE: This class is auto generated by the swagger code generator program.
 * https://github.com/swagger-api/swagger-codegen.git
 * Do not edit the class manually.
 */

package es.gossan.it.masmovil.client.model;

import java.util.Objects;

import com.google.gson.annotations.SerializedName;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * AccountRow
 */

@javax.annotation.processing.Generated(value = "io.swagger.codegen.v3.generators.java.JavaClientCodegen", date = "2022-09-21T11:43:18.819Z[GMT]")
public class AccountRow {
    @SerializedName("buildingPortal")
    private String buildingPortal = null;

    @SerializedName("corporateName")
    private String corporateName = null;

    @SerializedName("documentNumber")
    private String documentNumber = null;

    @SerializedName("documentType")
    private String documentType = null;

    @SerializedName("nationality")
    private String nationality = null;

    @SerializedName("door")
    private String door = null;

    @SerializedName("email")
    private String email = null;

    @SerializedName("flat")
    private String flat = null;

    @SerializedName("id")
    private String id = null;

    @SerializedName("name")
    private String name = null;

    @SerializedName("phone")
    private String phone = null;

    @SerializedName("postalCode")
    private String postalCode = null;

    @SerializedName("province")
    private String province = null;

    @SerializedName("region")
    private String region = null;

    @SerializedName("roadName")
    private String roadName = null;

    @SerializedName("roadNumber")
    private String roadNumber = null;

    @SerializedName("roadType")
    private String roadType = null;

    @SerializedName("stair")
    private String stair = null;

    @SerializedName("surname")
    private String surname = null;

    @SerializedName("town")
    private String town = null;

    @SerializedName("fax")
    private String fax = null;

    @SerializedName("mobile")
    private String mobile = null;

    @SerializedName("externalCode")
    private String externalCode = null;

    @SerializedName("accName")
    private String accName = null;

    public AccountRow buildingPortal(String buildingPortal) {
        this.buildingPortal = buildingPortal;
        return this;
    }

    /**
     * Portal
     * 
     * @return buildingPortal
     **/
    @Schema(example = "8", description = "Portal")
    public String getBuildingPortal() {
        return buildingPortal;
    }

    public void setBuildingPortal(String buildingPortal) {
        this.buildingPortal = buildingPortal;
    }

    public AccountRow corporateName(String corporateName) {
        this.corporateName = corporateName;
        return this;
    }

    /**
     * Razon Social del Titular, SOLO en caso de Tipo de Documento CIF
     * 
     * @return corporateName
     **/
    @Schema(example = "Empresa S.A.", description = "Razon Social del Titular, SOLO en caso de Tipo de Documento CIF")
    public String getCorporateName() {
        return corporateName;
    }

    public void setCorporateName(String corporateName) {
        this.corporateName = corporateName;
    }

    public AccountRow documentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
        return this;
    }

    /**
     * Numero de documento
     * 
     * @return documentNumber
     **/
    @Schema(example = "31319434N", description = "Numero de documento")
    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public AccountRow documentType(String documentType) {
        this.documentType = documentType;
        return this;
    }

    /**
     * Tipo de documento
     * 
     * @return documentType
     **/
    @Schema(example = "NIF", description = "Tipo de documento")
    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public AccountRow nationality(String nationality) {
        this.nationality = nationality;
        return this;
    }

    /**
     * País de origen del pasaporte, OBLIGATORIO en caso de seleccionar Pasaporte en documentType
     * 
     * @return nationality
     **/
    @Schema(example = "España", description = "País de origen del pasaporte, OBLIGATORIO en caso de seleccionar Pasaporte en documentType")
    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public AccountRow door(String door) {
        this.door = door;
        return this;
    }

    /**
     * Puerta
     * 
     * @return door
     **/
    @Schema(example = "A", description = "Puerta")
    public String getDoor() {
        return door;
    }

    public void setDoor(String door) {
        this.door = door;
    }

    public AccountRow email(String email) {
        this.email = email;
        return this;
    }

    /**
     * email
     * 
     * @return email
     **/
    @Schema(example = "31319434n@bonoa.com", description = "email")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public AccountRow flat(String flat) {
        this.flat = flat;
        return this;
    }

    /**
     * Piso
     * 
     * @return flat
     **/
    @Schema(example = "4", description = "Piso")
    public String getFlat() {
        return flat;
    }

    public void setFlat(String flat) {
        this.flat = flat;
    }

    public AccountRow id(String id) {
        this.id = id;
        return this;
    }

    /**
     * Id de Cliente
     * 
     * @return id
     **/
    @Schema(example = "0010C0000083qr9QAA", description = "Id de Cliente")
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public AccountRow name(String name) {
        this.name = name;
        return this;
    }

    /**
     * Portal
     * 
     * @return name
     **/
    @Schema(example = "Pedro", description = "Portal")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AccountRow phone(String phone) {
        this.phone = phone;
        return this;
    }

    /**
     * Teléfono
     * 
     * @return phone
     **/
    @Schema(example = "600000014", description = "Teléfono")
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public AccountRow postalCode(String postalCode) {
        this.postalCode = postalCode;
        return this;
    }

    /**
     * Código Postal
     * 
     * @return postalCode
     **/
    @Schema(example = "28108", description = "Código Postal")
    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public AccountRow province(String province) {
        this.province = province;
        return this;
    }

    /**
     * Provincia
     * 
     * @return province
     **/
    @Schema(example = "Madrid", description = "Provincia")
    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public AccountRow region(String region) {
        this.region = region;
        return this;
    }

    /**
     * Comunidad Autonoma
     * 
     * @return region
     **/
    @Schema(example = "Comunidad de Madrid", description = "Comunidad Autonoma")
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public AccountRow roadName(String roadName) {
        this.roadName = roadName;
        return this;
    }

    /**
     * Nombre de la vía
     * 
     * @return roadName
     **/
    @Schema(example = "De la Vega", description = "Nombre de la vía")
    public String getRoadName() {
        return roadName;
    }

    public void setRoadName(String roadName) {
        this.roadName = roadName;
    }

    public AccountRow roadNumber(String roadNumber) {
        this.roadNumber = roadNumber;
        return this;
    }

    /**
     * Numero de la vía
     * 
     * @return roadNumber
     **/
    @Schema(example = "15", description = "Numero de la vía")
    public String getRoadNumber() {
        return roadNumber;
    }

    public void setRoadNumber(String roadNumber) {
        this.roadNumber = roadNumber;
    }

    public AccountRow roadType(String roadType) {
        this.roadType = roadType;
        return this;
    }

    /**
     * Tipo de la vía
     * 
     * @return roadType
     **/
    @Schema(example = "Avenida", description = "Tipo de la vía")
    public String getRoadType() {
        return roadType;
    }

    public void setRoadType(String roadType) {
        this.roadType = roadType;
    }

    public AccountRow stair(String stair) {
        this.stair = stair;
        return this;
    }

    /**
     * Escalera
     * 
     * @return stair
     **/
    @Schema(example = "1", description = "Escalera")
    public String getStair() {
        return stair;
    }

    public void setStair(String stair) {
        this.stair = stair;
    }

    public AccountRow surname(String surname) {
        this.surname = surname;
        return this;
    }

    /**
     * Apellido
     * 
     * @return surname
     **/
    @Schema(example = "Pérez", description = "Apellido")
    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public AccountRow town(String town) {
        this.town = town;
        return this;
    }

    /**
     * Población
     * 
     * @return town
     **/
    @Schema(example = "Alcobendas", description = "Población")
    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public AccountRow fax(String fax) {
        this.fax = fax;
        return this;
    }

    /**
     * fax
     * 
     * @return fax
     **/
    @Schema(example = "31319434", description = "fax")
    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public AccountRow mobile(String mobile) {
        this.mobile = mobile;
        return this;
    }

    /**
     * Movil
     * 
     * @return mobile
     **/
    @Schema(example = "600000014", description = "Movil")
    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public AccountRow externalCode(String externalCode) {
        this.externalCode = externalCode;
        return this;
    }

    /**
     * externalCode
     * 
     * @return externalCode
     **/
    @Schema(example = "896969", description = "externalCode")
    public String getExternalCode() {
        return externalCode;
    }

    public void setExternalCode(String externalCode) {
        this.externalCode = externalCode;
    }

    public AccountRow accName(String accName) {
        this.accName = accName;
        return this;
    }

    /**
     * Nombre cuenta padre
     * 
     * @return accName
     **/
    @Schema(example = "896969", description = "Nombre cuenta padre")
    public String getAccName() {
        return accName;
    }

    public void setAccName(String accName) {
        this.accName = accName;
    }

    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AccountRow accountRow = (AccountRow) o;
        return Objects.equals(this.buildingPortal, accountRow.buildingPortal) && Objects.equals(this.corporateName, accountRow.corporateName)
                && Objects.equals(this.documentNumber, accountRow.documentNumber) && Objects.equals(this.documentType, accountRow.documentType)
                && Objects.equals(this.nationality, accountRow.nationality) && Objects.equals(this.door, accountRow.door)
                && Objects.equals(this.email, accountRow.email) && Objects.equals(this.flat, accountRow.flat)
                && Objects.equals(this.id, accountRow.id) && Objects.equals(this.name, accountRow.name)
                && Objects.equals(this.phone, accountRow.phone) && Objects.equals(this.postalCode, accountRow.postalCode)
                && Objects.equals(this.province, accountRow.province) && Objects.equals(this.region, accountRow.region)
                && Objects.equals(this.roadName, accountRow.roadName) && Objects.equals(this.roadNumber, accountRow.roadNumber)
                && Objects.equals(this.roadType, accountRow.roadType) && Objects.equals(this.stair, accountRow.stair)
                && Objects.equals(this.surname, accountRow.surname) && Objects.equals(this.town, accountRow.town)
                && Objects.equals(this.fax, accountRow.fax) && Objects.equals(this.mobile, accountRow.mobile)
                && Objects.equals(this.externalCode, accountRow.externalCode) && Objects.equals(this.accName, accountRow.accName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildingPortal, corporateName, documentNumber, documentType, nationality, door, email, flat, id, name, phone, postalCode,
                province, region, roadName, roadNumber, roadType, stair, surname, town, fax, mobile, externalCode, accName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AccountRow {\n");

        sb.append("    buildingPortal: ").append(toIndentedString(buildingPortal)).append("\n");
        sb.append("    corporateName: ").append(toIndentedString(corporateName)).append("\n");
        sb.append("    documentNumber: ").append(toIndentedString(documentNumber)).append("\n");
        sb.append("    documentType: ").append(toIndentedString(documentType)).append("\n");
        sb.append("    nationality: ").append(toIndentedString(nationality)).append("\n");
        sb.append("    door: ").append(toIndentedString(door)).append("\n");
        sb.append("    email: ").append(toIndentedString(email)).append("\n");
        sb.append("    flat: ").append(toIndentedString(flat)).append("\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
        sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
        sb.append("    province: ").append(toIndentedString(province)).append("\n");
        sb.append("    region: ").append(toIndentedString(region)).append("\n");
        sb.append("    roadName: ").append(toIndentedString(roadName)).append("\n");
        sb.append("    roadNumber: ").append(toIndentedString(roadNumber)).append("\n");
        sb.append("    roadType: ").append(toIndentedString(roadType)).append("\n");
        sb.append("    stair: ").append(toIndentedString(stair)).append("\n");
        sb.append("    surname: ").append(toIndentedString(surname)).append("\n");
        sb.append("    town: ").append(toIndentedString(town)).append("\n");
        sb.append("    fax: ").append(toIndentedString(fax)).append("\n");
        sb.append("    mobile: ").append(toIndentedString(mobile)).append("\n");
        sb.append("    externalCode: ").append(toIndentedString(externalCode)).append("\n");
        sb.append("    accName: ").append(toIndentedString(accName)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

}
