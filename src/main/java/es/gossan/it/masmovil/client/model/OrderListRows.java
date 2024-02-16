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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * OrderListRows
 */

@javax.annotation.processing.Generated(value = "io.swagger.codegen.v3.generators.java.JavaClientCodegen", date = "2022-09-21T11:43:18.819Z[GMT]")
public class OrderListRows {
    @SerializedName("id")
    private String id = null;

    @SerializedName("accountId")
    private String accountId = null;

    @SerializedName("name")
    private String name = null;

    @SerializedName("surname")
    private String surname = null;

    @SerializedName("productName")
    private String productName = null;

    @SerializedName("phone")
    private String phone = null;

    @SerializedName("orderType")
    private String orderType = null;

    /**
     * Estado, corresponde al campo DetalleEstado__c
     */
    @JsonAdapter(StatusEnum.Adapter.class)
    public enum StatusEnum {
        PENDIENTE("Pendiente"),

        ESPERANDO_PARA_ENVIAR("Esperando para enviar"),

        ENVIADA("Enviada"),

        COMPLETADA("Completada"),

        ERROR("Error"),

        ESPERANDO_PARA_CANCELAR("Esperando para cancelar"),

        CANCELADA("Cancelada"),

        CANCELANDO("Cancelando"),

        READY_FOR_SERVICE("Ready for Service");

        private String value;

        StatusEnum(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static StatusEnum fromValue(String input) {
            for (StatusEnum b : StatusEnum.values()) {
                if (b.value.equals(input)) {
                    return b;
                }
            }
            return null;
        }

        public static class Adapter extends TypeAdapter<StatusEnum> {
            @Override
            public void write(final JsonWriter jsonWriter, final StatusEnum enumeration) throws IOException {
                jsonWriter.value(String.valueOf(enumeration.getValue()));
            }

            @Override
            public StatusEnum read(final JsonReader jsonReader) throws IOException {
                Object value = jsonReader.nextString();
                return StatusEnum.fromValue((String) (value));
            }
        }
    }

    @SerializedName("status")
    private StatusEnum status = null;

    @SerializedName("createdDate")
    private String createdDate = null;

    @SerializedName("lastModifiedDate")
    private String lastModifiedDate = null;

    @SerializedName("detalleEstado")
    private String detalleEstado = null;

    @SerializedName("motivoCancelacion")
    private String motivoCancelacion = null;

    @SerializedName("submotivoCancelacion")
    private String submotivoCancelacion = null;

    @SerializedName("noRetorno")
    private Boolean noRetorno = null;

    @SerializedName("fechaPortabilidad")
    private String fechaPortabilidad = null;

    @SerializedName("Bono_Datos")
    private String bonoDatos = null;

    @SerializedName("Bono_SMS")
    private String bonoSMS = null;

    @SerializedName("Bono_Voz")
    private String bonoVoz = null;

    @SerializedName("ID_Tarificador")
    private String idTarificador = null;

    @SerializedName("productId")
    private String productId = null;

    @SerializedName("productRelation")
    private String productRelation = null;

    @SerializedName("maxNumTariff")
    private String maxNumTariff = null;

    @SerializedName("numTariff")
    private String numTariff = null;

    @SerializedName("initDate")
    private String initDate = null;

    @SerializedName("transactionId")
    private String transactionId = null;

    @SerializedName("retryParameters")
    private List<OrderListRowsRetryParameters> retryParameters = null;

    @SerializedName("attributes")
    private Attributes attributes = null;

    @SerializedName("simAttributes")
    private SimAttributes simAttributes = null;

    @SerializedName("tarAttributes")
    private TarAttributes tarAttributes = null;

    @SerializedName("promotions")
    private List<PromocionOrder> promotions = null;

    @SerializedName("additionalBonds")
    private List<BonoadicionalOrder> additionalBonds = null;

    public OrderListRows id(String id) {
        this.id = id;
        return this;
    }

    /**
     * Id de la orden
     * 
     * @return id
     **/
    @Schema(example = "8028E34500215wgQAA", description = "Id de la orden")
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public OrderListRows accountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    /**
     * Id de cliente
     * 
     * @return accountId
     **/
    @Schema(example = "0010C000008SAkAQAW", description = "Id de cliente")
    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public OrderListRows name(String name) {
        this.name = name;
        return this;
    }

    /**
     * Nombre del cliente
     * 
     * @return name
     **/
    @Schema(example = "Alberto", description = "Nombre del cliente")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public OrderListRows surname(String surname) {
        this.surname = surname;
        return this;
    }

    /**
     * Apellidos del cliente
     * 
     * @return surname
     **/
    @Schema(example = "Jimenez Castro", description = "Apellidos del cliente")
    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public OrderListRows productName(String productName) {
        this.productName = productName;
        return this;
    }

    /**
     * Nombre del producto
     * 
     * @return productName
     **/
    @Schema(example = "Tarifa Ilimitada CM LA 7", description = "Nombre del producto")
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public OrderListRows phone(String phone) {
        this.phone = phone;
        return this;
    }

    /**
     * Teléfono
     * 
     * @return phone
     **/
    @Schema(example = "616010101", description = "Teléfono")
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public OrderListRows orderType(String orderType) {
        this.orderType = orderType;
        return this;
    }

    /**
     * Tipo de orden
     * 
     * @return orderType
     **/
    @Schema(example = "OrderItem", description = "Tipo de orden")
    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public OrderListRows status(StatusEnum status) {
        this.status = status;
        return this;
    }

    /**
     * Estado, corresponde al campo DetalleEstado__c
     * 
     * @return status
     **/
    @Schema(example = "Esperando para enviar", description = "Estado, corresponde al campo DetalleEstado__c")
    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public OrderListRows createdDate(String createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    /**
     * Fecha de Solicitud
     * 
     * @return createdDate
     **/
    @Schema(example = "2020-01-09T16:14:07.000+0000", description = "Fecha de Solicitud")
    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public OrderListRows lastModifiedDate(String lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
        return this;
    }

    /**
     * Fecha Ultima Actualización
     * 
     * @return lastModifiedDate
     **/
    @Schema(example = "2020-01-09T16:14:21.000+0000", description = "Fecha Ultima Actualización")
    public String getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(String lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public OrderListRows detalleEstado(String detalleEstado) {
        this.detalleEstado = detalleEstado;
        return this;
    }

    /**
     * Error estado de la orden
     * 
     * @return detalleEstado
     **/
    @Schema(example = "Error", description = "Error estado de la orden")
    public String getDetalleEstado() {
        return detalleEstado;
    }

    public void setDetalleEstado(String detalleEstado) {
        this.detalleEstado = detalleEstado;
    }

    public OrderListRows motivoCancelacion(String motivoCancelacion) {
        this.motivoCancelacion = motivoCancelacion;
        return this;
    }

    /**
     * Motivo de cancelación de la orden
     * 
     * @return motivoCancelacion
     **/
    @Schema(example = "Inviabilidad Técnica", description = "Motivo de cancelación de la orden")
    public String getMotivoCancelacion() {
        return motivoCancelacion;
    }

    public void setMotivoCancelacion(String motivoCancelacion) {
        this.motivoCancelacion = motivoCancelacion;
    }

    public OrderListRows submotivoCancelacion(String submotivoCancelacion) {
        this.submotivoCancelacion = submotivoCancelacion;
        return this;
    }

    /**
     * Submotivo de cancelación de la orden
     * 
     * @return submotivoCancelacion
     **/
    @Schema(example = "Otros", description = "Submotivo de cancelación de la orden")
    public String getSubmotivoCancelacion() {
        return submotivoCancelacion;
    }

    public void setSubmotivoCancelacion(String submotivoCancelacion) {
        this.submotivoCancelacion = submotivoCancelacion;
    }

    public OrderListRows noRetorno(Boolean noRetorno) {
        this.noRetorno = noRetorno;
        return this;
    }

    /**
     * indica si se ha alcanzado el punto de no retorno
     * 
     * @return noRetorno
     **/
    @Schema(example = "true", description = "indica si se ha alcanzado el punto de no retorno")
    public Boolean isNoRetorno() {
        return noRetorno;
    }

    public void setNoRetorno(Boolean noRetorno) {
        this.noRetorno = noRetorno;
    }

    public OrderListRows fechaPortabilidad(String fechaPortabilidad) {
        this.fechaPortabilidad = fechaPortabilidad;
        return this;
    }

    /**
     * Fecha de planificada de entrega
     * 
     * @return fechaPortabilidad
     **/
    @Schema(example = "2021-02-02T19:44:22", description = "Fecha de planificada de entrega")
    public String getFechaPortabilidad() {
        return fechaPortabilidad;
    }

    public void setFechaPortabilidad(String fechaPortabilidad) {
        this.fechaPortabilidad = fechaPortabilidad;
    }

    public OrderListRows bonoDatos(String bonoDatos) {
        this.bonoDatos = bonoDatos;
        return this;
    }

    /**
     * Bono_Datos
     * 
     * @return bonoDatos
     **/
    @Schema(example = "2 GB", description = "Bono_Datos")
    public String getBonoDatos() {
        return bonoDatos;
    }

    public void setBonoDatos(String bonoDatos) {
        this.bonoDatos = bonoDatos;
    }

    public OrderListRows bonoSMS(String bonoSMS) {
        this.bonoSMS = bonoSMS;
        return this;
    }

    /**
     * Bono_SMS
     * 
     * @return bonoSMS
     **/
    @Schema(example = "2 GB", description = "Bono_SMS")
    public String getBonoSMS() {
        return bonoSMS;
    }

    public void setBonoSMS(String bonoSMS) {
        this.bonoSMS = bonoSMS;
    }

    public OrderListRows bonoVoz(String bonoVoz) {
        this.bonoVoz = bonoVoz;
        return this;
    }

    /**
     * Bono_Voz
     * 
     * @return bonoVoz
     **/
    @Schema(example = "2 GB", description = "Bono_Voz")
    public String getBonoVoz() {
        return bonoVoz;
    }

    public void setBonoVoz(String bonoVoz) {
        this.bonoVoz = bonoVoz;
    }

    public OrderListRows idTarificador(String idTarificador) {
        this.idTarificador = idTarificador;
        return this;
    }

    /**
     * ID_Tarificador
     * 
     * @return idTarificador
     **/
    @Schema(example = "CM_POSTPAGO_MINIMAX_NOV19", description = "ID_Tarificador")
    public String getIdTarificador() {
        return idTarificador;
    }

    public void setIdTarificador(String idTarificador) {
        this.idTarificador = idTarificador;
    }

    public OrderListRows productId(String productId) {
        this.productId = productId;
        return this;
    }

    /**
     * Id de producto
     * 
     * @return productId
     **/
    @Schema(example = "01t8E0000094Zj7QAE", description = "Id de producto")
    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public OrderListRows productRelation(String productRelation) {
        this.productRelation = productRelation;
        return this;
    }

    /**
     * Producto Relacionado
     * 
     * @return productRelation
     **/
    @Schema(example = "C000002379", description = "Producto Relacionado")
    public String getProductRelation() {
        return productRelation;
    }

    public void setProductRelation(String productRelation) {
        this.productRelation = productRelation;
    }

    public OrderListRows maxNumTariff(String maxNumTariff) {
        this.maxNumTariff = maxNumTariff;
        return this;
    }

    /**
     * Número máximo de tarifas
     * 
     * @return maxNumTariff
     **/
    @Schema(example = "3", description = "Número máximo de tarifas")
    public String getMaxNumTariff() {
        return maxNumTariff;
    }

    public void setMaxNumTariff(String maxNumTariff) {
        this.maxNumTariff = maxNumTariff;
    }

    public OrderListRows numTariff(String numTariff) {
        this.numTariff = numTariff;
        return this;
    }

    /**
     * Número de tarifas
     * 
     * @return numTariff
     **/
    @Schema(example = "0", description = "Número de tarifas")
    public String getNumTariff() {
        return numTariff;
    }

    public void setNumTariff(String numTariff) {
        this.numTariff = numTariff;
    }

    public OrderListRows initDate(String initDate) {
        this.initDate = initDate;
        return this;
    }

    /**
     * Fecha de inicio
     * 
     * @return initDate
     **/
    @Schema(example = "2020-01-09", description = "Fecha de inicio")
    public String getInitDate() {
        return initDate;
    }

    public void setInitDate(String initDate) {
        this.initDate = initDate;
    }

    public OrderListRows transactionId(String transactionId) {
        this.transactionId = transactionId;
        return this;
    }

    /**
     * Id identificador de línea al dar de alta.
     * 
     * @return transactionId
     **/
    @Schema(example = "12345600", description = "Id identificador de línea al dar de alta.")
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public OrderListRows retryParameters(List<OrderListRowsRetryParameters> retryParameters) {
        this.retryParameters = retryParameters;
        return this;
    }

    public OrderListRows addRetryParametersItem(OrderListRowsRetryParameters retryParametersItem) {
        if (this.retryParameters == null) {
            this.retryParameters = new ArrayList<OrderListRowsRetryParameters>();
        }
        this.retryParameters.add(retryParametersItem);
        return this;
    }

    /**
     * listado de parámetros reintentables
     * 
     * @return retryParameters
     **/
    @Schema(description = "listado de parámetros reintentables")
    public List<OrderListRowsRetryParameters> getRetryParameters() {
        return retryParameters;
    }

    public void setRetryParameters(List<OrderListRowsRetryParameters> retryParameters) {
        this.retryParameters = retryParameters;
    }

    public OrderListRows attributes(Attributes attributes) {
        this.attributes = attributes;
        return this;
    }

    /**
     * Get attributes
     * 
     * @return attributes
     **/
    @Schema(description = "")
    public Attributes getAttributes() {
        return attributes;
    }

    public void setAttributes(Attributes attributes) {
        this.attributes = attributes;
    }

    public OrderListRows simAttributes(SimAttributes simAttributes) {
        this.simAttributes = simAttributes;
        return this;
    }

    /**
     * Get simAttributes
     * 
     * @return simAttributes
     **/
    @Schema(description = "")
    public SimAttributes getSimAttributes() {
        return simAttributes;
    }

    public void setSimAttributes(SimAttributes simAttributes) {
        this.simAttributes = simAttributes;
    }

    public OrderListRows tarAttributes(TarAttributes tarAttributes) {
        this.tarAttributes = tarAttributes;
        return this;
    }

    /**
     * Get tarAttributes
     * 
     * @return tarAttributes
     **/
    @Schema(description = "")
    public TarAttributes getTarAttributes() {
        return tarAttributes;
    }

    public void setTarAttributes(TarAttributes tarAttributes) {
        this.tarAttributes = tarAttributes;
    }

    public OrderListRows promotions(List<PromocionOrder> promotions) {
        this.promotions = promotions;
        return this;
    }

    public OrderListRows addPromotionsItem(PromocionOrder promotionsItem) {
        if (this.promotions == null) {
            this.promotions = new ArrayList<PromocionOrder>();
        }
        this.promotions.add(promotionsItem);
        return this;
    }

    /**
     * Get promotions
     * 
     * @return promotions
     **/
    @Schema(description = "")
    public List<PromocionOrder> getPromotions() {
        return promotions;
    }

    public void setPromotions(List<PromocionOrder> promotions) {
        this.promotions = promotions;
    }

    public OrderListRows additionalBonds(List<BonoadicionalOrder> additionalBonds) {
        this.additionalBonds = additionalBonds;
        return this;
    }

    public OrderListRows addAdditionalBondsItem(BonoadicionalOrder additionalBondsItem) {
        if (this.additionalBonds == null) {
            this.additionalBonds = new ArrayList<BonoadicionalOrder>();
        }
        this.additionalBonds.add(additionalBondsItem);
        return this;
    }

    /**
     * Get additionalBonds
     * 
     * @return additionalBonds
     **/
    @Schema(description = "")
    public List<BonoadicionalOrder> getAdditionalBonds() {
        return additionalBonds;
    }

    public void setAdditionalBonds(List<BonoadicionalOrder> additionalBonds) {
        this.additionalBonds = additionalBonds;
    }

    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        OrderListRows orderListRows = (OrderListRows) o;
        return Objects.equals(this.id, orderListRows.id) && Objects.equals(this.accountId, orderListRows.accountId)
                && Objects.equals(this.name, orderListRows.name) && Objects.equals(this.surname, orderListRows.surname)
                && Objects.equals(this.productName, orderListRows.productName) && Objects.equals(this.phone, orderListRows.phone)
                && Objects.equals(this.orderType, orderListRows.orderType) && Objects.equals(this.status, orderListRows.status)
                && Objects.equals(this.createdDate, orderListRows.createdDate)
                && Objects.equals(this.lastModifiedDate, orderListRows.lastModifiedDate)
                && Objects.equals(this.detalleEstado, orderListRows.detalleEstado)
                && Objects.equals(this.motivoCancelacion, orderListRows.motivoCancelacion)
                && Objects.equals(this.submotivoCancelacion, orderListRows.submotivoCancelacion)
                && Objects.equals(this.noRetorno, orderListRows.noRetorno) && Objects.equals(this.fechaPortabilidad, orderListRows.fechaPortabilidad)
                && Objects.equals(this.bonoDatos, orderListRows.bonoDatos) && Objects.equals(this.bonoSMS, orderListRows.bonoSMS)
                && Objects.equals(this.bonoVoz, orderListRows.bonoVoz) && Objects.equals(this.idTarificador, orderListRows.idTarificador)
                && Objects.equals(this.productId, orderListRows.productId) && Objects.equals(this.productRelation, orderListRows.productRelation)
                && Objects.equals(this.maxNumTariff, orderListRows.maxNumTariff) && Objects.equals(this.numTariff, orderListRows.numTariff)
                && Objects.equals(this.initDate, orderListRows.initDate) && Objects.equals(this.transactionId, orderListRows.transactionId)
                && Objects.equals(this.retryParameters, orderListRows.retryParameters) && Objects.equals(this.attributes, orderListRows.attributes)
                && Objects.equals(this.simAttributes, orderListRows.simAttributes) && Objects.equals(this.tarAttributes, orderListRows.tarAttributes)
                && Objects.equals(this.promotions, orderListRows.promotions) && Objects.equals(this.additionalBonds, orderListRows.additionalBonds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, accountId, name, surname, productName, phone, orderType, status, createdDate, lastModifiedDate, detalleEstado,
                motivoCancelacion, submotivoCancelacion, noRetorno, fechaPortabilidad, bonoDatos, bonoSMS, bonoVoz, idTarificador, productId,
                productRelation, maxNumTariff, numTariff, initDate, transactionId, retryParameters, attributes, simAttributes, tarAttributes,
                promotions, additionalBonds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class OrderListRows {\n");

        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    accountId: ").append(toIndentedString(accountId)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    surname: ").append(toIndentedString(surname)).append("\n");
        sb.append("    productName: ").append(toIndentedString(productName)).append("\n");
        sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
        sb.append("    orderType: ").append(toIndentedString(orderType)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
        sb.append("    lastModifiedDate: ").append(toIndentedString(lastModifiedDate)).append("\n");
        sb.append("    detalleEstado: ").append(toIndentedString(detalleEstado)).append("\n");
        sb.append("    motivoCancelacion: ").append(toIndentedString(motivoCancelacion)).append("\n");
        sb.append("    submotivoCancelacion: ").append(toIndentedString(submotivoCancelacion)).append("\n");
        sb.append("    noRetorno: ").append(toIndentedString(noRetorno)).append("\n");
        sb.append("    fechaPortabilidad: ").append(toIndentedString(fechaPortabilidad)).append("\n");
        sb.append("    bonoDatos: ").append(toIndentedString(bonoDatos)).append("\n");
        sb.append("    bonoSMS: ").append(toIndentedString(bonoSMS)).append("\n");
        sb.append("    bonoVoz: ").append(toIndentedString(bonoVoz)).append("\n");
        sb.append("    idTarificador: ").append(toIndentedString(idTarificador)).append("\n");
        sb.append("    productId: ").append(toIndentedString(productId)).append("\n");
        sb.append("    productRelation: ").append(toIndentedString(productRelation)).append("\n");
        sb.append("    maxNumTariff: ").append(toIndentedString(maxNumTariff)).append("\n");
        sb.append("    numTariff: ").append(toIndentedString(numTariff)).append("\n");
        sb.append("    initDate: ").append(toIndentedString(initDate)).append("\n");
        sb.append("    transactionId: ").append(toIndentedString(transactionId)).append("\n");
        sb.append("    retryParameters: ").append(toIndentedString(retryParameters)).append("\n");
        sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
        sb.append("    simAttributes: ").append(toIndentedString(simAttributes)).append("\n");
        sb.append("    tarAttributes: ").append(toIndentedString(tarAttributes)).append("\n");
        sb.append("    promotions: ").append(toIndentedString(promotions)).append("\n");
        sb.append("    additionalBonds: ").append(toIndentedString(additionalBonds)).append("\n");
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
