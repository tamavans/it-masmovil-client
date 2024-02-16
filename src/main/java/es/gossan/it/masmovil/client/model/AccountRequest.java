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

import java.io.IOException;
import java.util.Objects;

import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * AccountRequest
 */

@javax.annotation.processing.Generated(value = "io.swagger.codegen.v3.generators.java.JavaClientCodegen", date = "2022-09-21T11:43:18.819Z[GMT]")
public class AccountRequest {
    @SerializedName("buildingPortal")
    private String buildingPortal = null;

    @SerializedName("corporateName")
    private String corporateName = null;

    @SerializedName("documentNumber")
    private String documentNumber = null;

    /**
     * Tipo de documento (CIF &#x3D; 1, NIF &#x3D; 2, NIE &#x3D; 3, PASAPORTE &#x3D; 5)
     */
    @JsonAdapter(DocumentTypeEnum.Adapter.class)
    public enum DocumentTypeEnum {
        CIF("1"), NIF("2"), NIE("3"), PASAPORTE("5");

        private String value;

        DocumentTypeEnum(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static DocumentTypeEnum fromValue(String input) {
            for (DocumentTypeEnum b : DocumentTypeEnum.values()) {
                if (b.value.equals(input)) {
                    return b;
                }
            }
            return null;
        }

        public static class Adapter extends TypeAdapter<DocumentTypeEnum> {
            @Override
            public void write(final JsonWriter jsonWriter, final DocumentTypeEnum enumeration) throws IOException {
                jsonWriter.value(String.valueOf(enumeration.getValue()));
            }

            @Override
            public DocumentTypeEnum read(final JsonReader jsonReader) throws IOException {
                Object value = jsonReader.nextString();
                return DocumentTypeEnum.fromValue((String) (value));
            }
        }
    }

    @SerializedName("documentType")
    private DocumentTypeEnum documentType = null;

    @SerializedName("nationality")
    private String nationality = null;

    @SerializedName("door")
    private String door = null;

    @SerializedName("email")
    private String email = null;

    @SerializedName("flat")
    private String flat = null;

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

    public AccountRequest buildingPortal(String buildingPortal) {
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

    public AccountRequest corporateName(String corporateName) {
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

    public AccountRequest documentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
        return this;
    }

    /**
     * Numero de documento
     * 
     * @return documentNumber
     **/
    @Schema(example = "31319434N", required = true, description = "Numero de documento")
    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public AccountRequest documentType(DocumentTypeEnum documentType) {
        this.documentType = documentType;
        return this;
    }

    /**
     * Tipo de documento (CIF &#x3D; 1, NIF &#x3D; 2, NIE &#x3D; 3, PASAPORTE &#x3D; 5)
     * 
     * @return documentType
     **/
    @Schema(example = "2", required = true, description = "Tipo de documento (CIF = 1, NIF = 2, NIE = 3, PASAPORTE = 5)")
    public DocumentTypeEnum getDocumentType() {
        return documentType;
    }

    public void setDocumentType(DocumentTypeEnum documentType) {
        this.documentType = documentType;
    }

    public AccountRequest nationality(String nationality) {
        this.nationality = nationality;
        return this;
    }

    /**
     * País de origen del pasaporte, OBLIGATORIO en caso de seleccionar Pasaporte en documentType
     * 
     * @return nationality
     **/
    @Schema(example = "ES", description = "País de origen del pasaporte, OBLIGATORIO en caso de seleccionar Pasaporte en documentType")
    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public AccountRequest door(String door) {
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

    public AccountRequest email(String email) {
        this.email = email;
        return this;
    }

    /**
     * email
     * 
     * @return email
     **/
    @Schema(example = "31319434n@bonoa.com", required = true, description = "email")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public AccountRequest flat(String flat) {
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

    public AccountRequest name(String name) {
        this.name = name;
        return this;
    }

    /**
     * Portal
     * 
     * @return name
     **/
    @Schema(example = "Pedro", required = true, description = "Portal")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AccountRequest phone(String phone) {
        this.phone = phone;
        return this;
    }

    /**
     * Teléfono
     * 
     * @return phone
     **/
    @Schema(example = "600000014", required = true, description = "Teléfono")
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public AccountRequest postalCode(String postalCode) {
        this.postalCode = postalCode;
        return this;
    }

    /**
     * Código Postal
     * 
     * @return postalCode
     **/
    @Schema(example = "28108", required = true, description = "Código Postal")
    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public AccountRequest province(String province) {
        this.province = province;
        return this;
    }

    /**
     * Provincia
     * 
     * @return province
     **/
    @Schema(example = "28", required = true, description = "Provincia")
    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public AccountRequest region(String region) {
        this.region = region;
        return this;
    }

    /**
     * Comunidad Autonoma
     * 
     * @return region
     **/
    @Schema(example = "13", required = true, description = "Comunidad Autonoma")
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public AccountRequest roadName(String roadName) {
        this.roadName = roadName;
        return this;
    }

    /**
     * Nombre de la vía
     * 
     * @return roadName
     **/
    @Schema(example = "De la Vega", required = true, description = "Nombre de la vía")
    public String getRoadName() {
        return roadName;
    }

    public void setRoadName(String roadName) {
        this.roadName = roadName;
    }

    public AccountRequest roadNumber(String roadNumber) {
        this.roadNumber = roadNumber;
        return this;
    }

    /**
     * Numeor de la vía
     * 
     * @return roadNumber
     **/
    @Schema(example = "15", required = true, description = "Numeor de la vía")
    public String getRoadNumber() {
        return roadNumber;
    }

    public void setRoadNumber(String roadNumber) {
        this.roadNumber = roadNumber;
    }

    public AccountRequest roadType(String roadType) {
        this.roadType = roadType;
        return this;
    }

    /**
     * Tipo de la vía
     * 
     * @return roadType
     **/
    @Schema(example = "Avenida", required = true, description = "Tipo de la vía")
    public String getRoadType() {
        return roadType;
    }

    public void setRoadType(String roadType) {
        this.roadType = roadType;
    }

    public AccountRequest stair(String stair) {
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

    public AccountRequest surname(String surname) {
        this.surname = surname;
        return this;
    }

    /**
     * Apellido
     * 
     * @return surname
     **/
    @Schema(example = "Pérez", required = true, description = "Apellido")
    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public AccountRequest town(String town) {
        this.town = town;
        return this;
    }

    /**
     * Población
     * 
     * @return town
     **/
    @Schema(example = "Alcobendas", required = true, description = "Población")
    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public AccountRequest fax(String fax) {
        this.fax = fax;
        return this;
    }

    /**
     * fax
     * 
     * @return fax
     **/
    @Schema(example = "23212121", description = "fax")
    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public AccountRequest mobile(String mobile) {
        this.mobile = mobile;
        return this;
    }

    /**
     * Móvil
     * 
     * @return mobile
     **/
    @Schema(example = "601474747", description = "Móvil")
    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public AccountRequest externalCode(String externalCode) {
        this.externalCode = externalCode;
        return this;
    }

    /**
     * Código externo
     * 
     * @return externalCode
     **/
    @Schema(example = "236589", description = "Código externo")
    public String getExternalCode() {
        return externalCode;
    }

    public void setExternalCode(String externalCode) {
        this.externalCode = externalCode;
    }

    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AccountRequest accountRequest = (AccountRequest) o;
        return Objects.equals(this.buildingPortal, accountRequest.buildingPortal) && Objects.equals(this.corporateName, accountRequest.corporateName)
                && Objects.equals(this.documentNumber, accountRequest.documentNumber)
                && Objects.equals(this.documentType, accountRequest.documentType) && Objects.equals(this.nationality, accountRequest.nationality)
                && Objects.equals(this.door, accountRequest.door) && Objects.equals(this.email, accountRequest.email)
                && Objects.equals(this.flat, accountRequest.flat) && Objects.equals(this.name, accountRequest.name)
                && Objects.equals(this.phone, accountRequest.phone) && Objects.equals(this.postalCode, accountRequest.postalCode)
                && Objects.equals(this.province, accountRequest.province) && Objects.equals(this.region, accountRequest.region)
                && Objects.equals(this.roadName, accountRequest.roadName) && Objects.equals(this.roadNumber, accountRequest.roadNumber)
                && Objects.equals(this.roadType, accountRequest.roadType) && Objects.equals(this.stair, accountRequest.stair)
                && Objects.equals(this.surname, accountRequest.surname) && Objects.equals(this.town, accountRequest.town)
                && Objects.equals(this.fax, accountRequest.fax) && Objects.equals(this.mobile, accountRequest.mobile)
                && Objects.equals(this.externalCode, accountRequest.externalCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildingPortal, corporateName, documentNumber, documentType, nationality, door, email, flat, name, phone, postalCode,
                province, region, roadName, roadNumber, roadType, stair, surname, town, fax, mobile, externalCode);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AccountRequest {\n");

        sb.append("    buildingPortal: ").append(toIndentedString(buildingPortal)).append("\n");
        sb.append("    corporateName: ").append(toIndentedString(corporateName)).append("\n");
        sb.append("    documentNumber: ").append(toIndentedString(documentNumber)).append("\n");
        sb.append("    documentType: ").append(toIndentedString(documentType)).append("\n");
        sb.append("    nationality: ").append(toIndentedString(nationality)).append("\n");
        sb.append("    door: ").append(toIndentedString(door)).append("\n");
        sb.append("    email: ").append(toIndentedString(email)).append("\n");
        sb.append("    flat: ").append(toIndentedString(flat)).append("\n");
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
