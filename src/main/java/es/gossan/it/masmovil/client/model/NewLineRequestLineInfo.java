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
 * NewLineRequestLineInfo
 */

@javax.annotation.processing.Generated(value = "io.swagger.codegen.v3.generators.java.JavaClientCodegen", date = "2022-09-21T11:43:18.819Z[GMT]")
public class NewLineRequestLineInfo {
    @SerializedName("idLine")
    private String idLine = null;

    @SerializedName("surname")
    private String surname = null;

    @SerializedName("docid")
    private String docid = null;

    @SerializedName("iccid")
    private String iccid = null;

    @SerializedName("iccid_donante")
    private String iccidDonante = null;

    @SerializedName("phoneNumber")
    private String phoneNumber = null;

    @SerializedName("name")
    private String name = null;

    @SerializedName("donorOperator")
    private String donorOperator = null;

    @SerializedName("corporateName")
    private String corporateName = null;

    /**
     * Tipo de Documento Nacional de Identificacion. Obligatorio
     */
    @JsonAdapter(DocumentTypeEnum.Adapter.class)
    public enum DocumentTypeEnum {
        CIF("CIF"), NIF("NIF"), NIE("NIE"), PASAPORTE("Pasaporte");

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

    @SerializedName("donorCountry")
    private String donorCountry = null;

    @SerializedName("portabilityDate")
    private String portabilityDate = null;

    @SerializedName("productInfo")
    private NewLineRequestProductInfo productInfo = null;

    public NewLineRequestLineInfo idLine(String idLine) {
        this.idLine = idLine;
        return this;
    }

    /**
     * Id identificador de línea a dar de alta. Obligatorio debe ser código único dentro de cada transacción
     * 
     * @return idLine
     **/
    @Schema(example = "1", description = "Id identificador de línea a dar de alta. Obligatorio debe ser código único dentro de cada transacción")
    public String getIdLine() {
        return idLine;
    }

    public void setIdLine(String idLine) {
        this.idLine = idLine;
    }

    public NewLineRequestLineInfo surname(String surname) {
        this.surname = surname;
        return this;
    }

    /**
     * Apellidos del Titular. Obligatorio SOLO si documentType es NIF, NIE o Pasaporte
     * 
     * @return surname
     **/
    @Schema(example = "Garcia", description = "Apellidos del Titular. Obligatorio SOLO si documentType es NIF, NIE o Pasaporte")
    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public NewLineRequestLineInfo docid(String docid) {
        this.docid = docid;
        return this;
    }

    /**
     * Documento de Identificacion. Solo si Portabilidad
     * 
     * @return docid
     **/
    @Schema(example = "A18582908", description = "Documento de Identificacion. Solo si Portabilidad")
    public String getDocid() {
        return docid;
    }

    public void setDocid(String docid) {
        this.docid = docid;
    }

    public NewLineRequestLineInfo iccid(String iccid) {
        this.iccid = iccid;
        return this;
    }

    /**
     * ICCID Receptor. Obligatorio
     * 
     * @return iccid
     **/
    @Schema(example = "8934046318031035250", description = "ICCID Receptor. Obligatorio")
    public String getIccid() {
        return iccid;
    }

    public void setIccid(String iccid) {
        this.iccid = iccid;
    }

    public NewLineRequestLineInfo iccidDonante(String iccidDonante) {
        this.iccidDonante = iccidDonante;
        return this;
    }

    /**
     * ICCID Donante. SOLO en caso de Portabilidad y Tipo de Línea PREPAGO. Obligatorio SOLO si es Portabilidad prepago
     * 
     * @return iccidDonante
     **/
    @Schema(example = "8934046318031035245", description = "ICCID Donante. SOLO en caso de Portabilidad y Tipo de Línea PREPAGO. Obligatorio SOLO si es Portabilidad prepago")
    public String getIccidDonante() {
        return iccidDonante;
    }

    public void setIccidDonante(String iccidDonante) {
        this.iccidDonante = iccidDonante;
    }

    public NewLineRequestLineInfo phoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    /**
     * Numero de Teléfono. Obligatorio si es Portabilidad
     * 
     * @return phoneNumber
     **/
    @Schema(example = "616010101", description = "Numero de Teléfono. Obligatorio si es Portabilidad")
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public NewLineRequestLineInfo name(String name) {
        this.name = name;
        return this;
    }

    /**
     * Nombre del Titular. Obligatorio SOLO si documentType es NIF, NIE o Pasaporte
     * 
     * @return name
     **/
    @Schema(example = "Antonio", description = "Nombre del Titular. Obligatorio SOLO si documentType es NIF, NIE o Pasaporte")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public NewLineRequestLineInfo donorOperator(String donorOperator) {
        this.donorOperator = donorOperator;
        return this;
    }

    /**
     * Codigo de Operador Actual. Obligatorio SOLO si es Portabilidad
     * 
     * @return donorOperator
     **/
    @Schema(example = "223", description = "Codigo de Operador Actual. Obligatorio SOLO si es Portabilidad")
    public String getDonorOperator() {
        return donorOperator;
    }

    public void setDonorOperator(String donorOperator) {
        this.donorOperator = donorOperator;
    }

    public NewLineRequestLineInfo corporateName(String corporateName) {
        this.corporateName = corporateName;
        return this;
    }

    /**
     * Razon Social del Titular. Obligatorio SOLO si documentType es CIF
     * 
     * @return corporateName
     **/
    @Schema(example = "Empresa S.A.", description = "Razon Social del Titular. Obligatorio SOLO si documentType es CIF")
    public String getCorporateName() {
        return corporateName;
    }

    public void setCorporateName(String corporateName) {
        this.corporateName = corporateName;
    }

    public NewLineRequestLineInfo documentType(DocumentTypeEnum documentType) {
        this.documentType = documentType;
        return this;
    }

    /**
     * Tipo de Documento Nacional de Identificacion. Obligatorio
     * 
     * @return documentType
     **/
    @Schema(example = "NIF", description = "Tipo de Documento Nacional de Identificacion. Obligatorio")
    public DocumentTypeEnum getDocumentType() {
        return documentType;
    }

    public void setDocumentType(DocumentTypeEnum documentType) {
        this.documentType = documentType;
    }

    public NewLineRequestLineInfo donorCountry(String donorCountry) {
        this.donorCountry = donorCountry;
        return this;
    }

    /**
     * País de origen del pasaporte, OBLIGATORIO en caso de seleccionar Pasaporte en documentType
     * 
     * @return donorCountry
     **/
    @Schema(example = "ES", description = "País de origen del pasaporte, OBLIGATORIO en caso de seleccionar Pasaporte en documentType")
    public String getDonorCountry() {
        return donorCountry;
    }

    public void setDonorCountry(String donorCountry) {
        this.donorCountry = donorCountry;
    }

    public NewLineRequestLineInfo portabilityDate(String portabilityDate) {
        this.portabilityDate = portabilityDate;
        return this;
    }

    /**
     * Fecha de la portabilidad. Opcional, SOLO se informa si es Portabilidad, con formato YYYY-MM-DD
     * 
     * @return portabilityDate
     **/
    @Schema(example = "2020-02-06", description = "Fecha de la portabilidad. Opcional, SOLO se informa si es Portabilidad, con formato YYYY-MM-DD")
    public String getPortabilityDate() {
        return portabilityDate;
    }

    public void setPortabilityDate(String portabilityDate) {
        this.portabilityDate = portabilityDate;
    }

    public NewLineRequestLineInfo productInfo(NewLineRequestProductInfo productInfo) {
        this.productInfo = productInfo;
        return this;
    }

    /**
     * Get productInfo
     * 
     * @return productInfo
     **/
    @Schema(description = "")
    public NewLineRequestProductInfo getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(NewLineRequestProductInfo productInfo) {
        this.productInfo = productInfo;
    }

    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NewLineRequestLineInfo newLineRequestLineInfo = (NewLineRequestLineInfo) o;
        return Objects.equals(this.idLine, newLineRequestLineInfo.idLine) && Objects.equals(this.surname, newLineRequestLineInfo.surname)
                && Objects.equals(this.docid, newLineRequestLineInfo.docid) && Objects.equals(this.iccid, newLineRequestLineInfo.iccid)
                && Objects.equals(this.iccidDonante, newLineRequestLineInfo.iccidDonante)
                && Objects.equals(this.phoneNumber, newLineRequestLineInfo.phoneNumber) && Objects.equals(this.name, newLineRequestLineInfo.name)
                && Objects.equals(this.donorOperator, newLineRequestLineInfo.donorOperator)
                && Objects.equals(this.corporateName, newLineRequestLineInfo.corporateName)
                && Objects.equals(this.documentType, newLineRequestLineInfo.documentType)
                && Objects.equals(this.donorCountry, newLineRequestLineInfo.donorCountry)
                && Objects.equals(this.portabilityDate, newLineRequestLineInfo.portabilityDate)
                && Objects.equals(this.productInfo, newLineRequestLineInfo.productInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idLine, surname, docid, iccid, iccidDonante, phoneNumber, name, donorOperator, corporateName, documentType, donorCountry,
                portabilityDate, productInfo);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NewLineRequestLineInfo {\n");

        sb.append("    idLine: ").append(toIndentedString(idLine)).append("\n");
        sb.append("    surname: ").append(toIndentedString(surname)).append("\n");
        sb.append("    docid: ").append(toIndentedString(docid)).append("\n");
        sb.append("    iccid: ").append(toIndentedString(iccid)).append("\n");
        sb.append("    iccidDonante: ").append(toIndentedString(iccidDonante)).append("\n");
        sb.append("    phoneNumber: ").append(toIndentedString(phoneNumber)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    donorOperator: ").append(toIndentedString(donorOperator)).append("\n");
        sb.append("    corporateName: ").append(toIndentedString(corporateName)).append("\n");
        sb.append("    documentType: ").append(toIndentedString(documentType)).append("\n");
        sb.append("    donorCountry: ").append(toIndentedString(donorCountry)).append("\n");
        sb.append("    portabilityDate: ").append(toIndentedString(portabilityDate)).append("\n");
        sb.append("    productInfo: ").append(toIndentedString(productInfo)).append("\n");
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
