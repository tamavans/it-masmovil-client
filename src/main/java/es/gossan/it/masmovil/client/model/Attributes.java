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
 * Atributos de la orden
 */
@Schema(description = "Atributos de la orden")
@javax.annotation.processing.Generated(value = "io.swagger.codegen.v3.generators.java.JavaClientCodegen", date = "2022-09-21T11:43:18.819Z[GMT]")
public class Attributes {
    @SerializedName("Apellidos")
    private String apellidos = null;

    @SerializedName("Fecha_Portabilidad_Saliente")
    private String fechaPortabilidadSaliente = null;

    @SerializedName("ICCID_Donante")
    private String icCIDDonante = null;

    @SerializedName("Nombre")
    private String nombre = null;

    @SerializedName("Numero_de_Documento")
    private String numeroDeDocumento = null;

    @SerializedName("Operador_Donante_Movil")
    private String operadorDonanteMovil = null;

    @SerializedName("Operador_Receptor_Movil")
    private String operadorReceptorMovil = null;

    @SerializedName("Tipo_de_Documento")
    private String tipoDeDocumento = null;

    @SerializedName("Tipo_de_Linea")
    private String tipoDeLinea = null;

    @SerializedName("Fecha_de_solicitud_del_abonado")
    private String fechaDeSolicitudDelAbonado = null;

    @SerializedName("Porcentaje_Consumo_Bono_CO")
    private String porcentajeConsumoBonoCO = null;

    @SerializedName("Prod_Relacionado_CO")
    private String prodRelacionadoCO = null;

    public Attributes apellidos(String apellidos) {
        this.apellidos = apellidos;
        return this;
    }

    /**
     * Apellidos
     * 
     * @return apellidos
     **/
    @Schema(example = "Jimenez Castro", description = "Apellidos")
    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Attributes fechaPortabilidadSaliente(String fechaPortabilidadSaliente) {
        this.fechaPortabilidadSaliente = fechaPortabilidadSaliente;
        return this;
    }

    /**
     * Fecha de portabilidad saliente
     * 
     * @return fechaPortabilidadSaliente
     **/
    @Schema(example = "2020-01-09T16:14:07.000+0000", description = "Fecha de portabilidad saliente")
    public String getFechaPortabilidadSaliente() {
        return fechaPortabilidadSaliente;
    }

    public void setFechaPortabilidadSaliente(String fechaPortabilidadSaliente) {
        this.fechaPortabilidadSaliente = fechaPortabilidadSaliente;
    }

    public Attributes icCIDDonante(String icCIDDonante) {
        this.icCIDDonante = icCIDDonante;
        return this;
    }

    /**
     * Iccid donante
     * 
     * @return icCIDDonante
     **/
    @Schema(example = "8934046318031035245", description = "Iccid donante")
    public String getIcCIDDonante() {
        return icCIDDonante;
    }

    public void setIcCIDDonante(String icCIDDonante) {
        this.icCIDDonante = icCIDDonante;
    }

    public Attributes nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    /**
     * Nombre
     * 
     * @return nombre
     **/
    @Schema(example = "Alberto", description = "Nombre")
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Attributes numeroDeDocumento(String numeroDeDocumento) {
        this.numeroDeDocumento = numeroDeDocumento;
        return this;
    }

    /**
     * Número de documento
     * 
     * @return numeroDeDocumento
     **/
    @Schema(example = "55612092R", description = "Número de documento")
    public String getNumeroDeDocumento() {
        return numeroDeDocumento;
    }

    public void setNumeroDeDocumento(String numeroDeDocumento) {
        this.numeroDeDocumento = numeroDeDocumento;
    }

    public Attributes operadorDonanteMovil(String operadorDonanteMovil) {
        this.operadorDonanteMovil = operadorDonanteMovil;
        return this;
    }

    /**
     * Operador donante
     * 
     * @return operadorDonanteMovil
     **/
    @Schema(example = "AIRE NETWORKS", description = "Operador donante")
    public String getOperadorDonanteMovil() {
        return operadorDonanteMovil;
    }

    public void setOperadorDonanteMovil(String operadorDonanteMovil) {
        this.operadorDonanteMovil = operadorDonanteMovil;
    }

    public Attributes operadorReceptorMovil(String operadorReceptorMovil) {
        this.operadorReceptorMovil = operadorReceptorMovil;
        return this;
    }

    /**
     * Operador receptor
     * 
     * @return operadorReceptorMovil
     **/
    @Schema(example = "AIRE NETWORKS", description = "Operador receptor")
    public String getOperadorReceptorMovil() {
        return operadorReceptorMovil;
    }

    public void setOperadorReceptorMovil(String operadorReceptorMovil) {
        this.operadorReceptorMovil = operadorReceptorMovil;
    }

    public Attributes tipoDeDocumento(String tipoDeDocumento) {
        this.tipoDeDocumento = tipoDeDocumento;
        return this;
    }

    /**
     * Tipo de documento
     * 
     * @return tipoDeDocumento
     **/
    @Schema(example = "NIF", description = "Tipo de documento")
    public String getTipoDeDocumento() {
        return tipoDeDocumento;
    }

    public void setTipoDeDocumento(String tipoDeDocumento) {
        this.tipoDeDocumento = tipoDeDocumento;
    }

    public Attributes tipoDeLinea(String tipoDeLinea) {
        this.tipoDeLinea = tipoDeLinea;
        return this;
    }

    /**
     * Tipo de línea
     * 
     * @return tipoDeLinea
     **/
    @Schema(example = "Portabilidad Postpago", description = "Tipo de línea")
    public String getTipoDeLinea() {
        return tipoDeLinea;
    }

    public void setTipoDeLinea(String tipoDeLinea) {
        this.tipoDeLinea = tipoDeLinea;
    }

    public Attributes fechaDeSolicitudDelAbonado(String fechaDeSolicitudDelAbonado) {
        this.fechaDeSolicitudDelAbonado = fechaDeSolicitudDelAbonado;
        return this;
    }

    /**
     * Fecha de solicitud del abonado
     * 
     * @return fechaDeSolicitudDelAbonado
     **/
    @Schema(example = "2020-01-09T16:14:07.000+0000", description = "Fecha de solicitud del abonado")
    public String getFechaDeSolicitudDelAbonado() {
        return fechaDeSolicitudDelAbonado;
    }

    public void setFechaDeSolicitudDelAbonado(String fechaDeSolicitudDelAbonado) {
        this.fechaDeSolicitudDelAbonado = fechaDeSolicitudDelAbonado;
    }

    public Attributes porcentajeConsumoBonoCO(String porcentajeConsumoBonoCO) {
        this.porcentajeConsumoBonoCO = porcentajeConsumoBonoCO;
        return this;
    }

    /**
     * Porcentaje de consumo del bono
     * 
     * @return porcentajeConsumoBonoCO
     **/
    @Schema(example = "50", description = "Porcentaje de consumo del bono")
    public String getPorcentajeConsumoBonoCO() {
        return porcentajeConsumoBonoCO;
    }

    public void setPorcentajeConsumoBonoCO(String porcentajeConsumoBonoCO) {
        this.porcentajeConsumoBonoCO = porcentajeConsumoBonoCO;
    }

    public Attributes prodRelacionadoCO(String prodRelacionadoCO) {
        this.prodRelacionadoCO = prodRelacionadoCO;
        return this;
    }

    /**
     * Producto relacionado
     * 
     * @return prodRelacionadoCO
     **/
    @Schema(example = "C000166800", description = "Producto relacionado")
    public String getProdRelacionadoCO() {
        return prodRelacionadoCO;
    }

    public void setProdRelacionadoCO(String prodRelacionadoCO) {
        this.prodRelacionadoCO = prodRelacionadoCO;
    }

    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Attributes attributes = (Attributes) o;
        return Objects.equals(this.apellidos, attributes.apellidos)
                && Objects.equals(this.fechaPortabilidadSaliente, attributes.fechaPortabilidadSaliente)
                && Objects.equals(this.icCIDDonante, attributes.icCIDDonante) && Objects.equals(this.nombre, attributes.nombre)
                && Objects.equals(this.numeroDeDocumento, attributes.numeroDeDocumento)
                && Objects.equals(this.operadorDonanteMovil, attributes.operadorDonanteMovil)
                && Objects.equals(this.operadorReceptorMovil, attributes.operadorReceptorMovil)
                && Objects.equals(this.tipoDeDocumento, attributes.tipoDeDocumento) && Objects.equals(this.tipoDeLinea, attributes.tipoDeLinea)
                && Objects.equals(this.fechaDeSolicitudDelAbonado, attributes.fechaDeSolicitudDelAbonado)
                && Objects.equals(this.porcentajeConsumoBonoCO, attributes.porcentajeConsumoBonoCO)
                && Objects.equals(this.prodRelacionadoCO, attributes.prodRelacionadoCO);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apellidos, fechaPortabilidadSaliente, icCIDDonante, nombre, numeroDeDocumento, operadorDonanteMovil,
                operadorReceptorMovil, tipoDeDocumento, tipoDeLinea, fechaDeSolicitudDelAbonado, porcentajeConsumoBonoCO, prodRelacionadoCO);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Attributes {\n");

        sb.append("    apellidos: ").append(toIndentedString(apellidos)).append("\n");
        sb.append("    fechaPortabilidadSaliente: ").append(toIndentedString(fechaPortabilidadSaliente)).append("\n");
        sb.append("    icCIDDonante: ").append(toIndentedString(icCIDDonante)).append("\n");
        sb.append("    nombre: ").append(toIndentedString(nombre)).append("\n");
        sb.append("    numeroDeDocumento: ").append(toIndentedString(numeroDeDocumento)).append("\n");
        sb.append("    operadorDonanteMovil: ").append(toIndentedString(operadorDonanteMovil)).append("\n");
        sb.append("    operadorReceptorMovil: ").append(toIndentedString(operadorReceptorMovil)).append("\n");
        sb.append("    tipoDeDocumento: ").append(toIndentedString(tipoDeDocumento)).append("\n");
        sb.append("    tipoDeLinea: ").append(toIndentedString(tipoDeLinea)).append("\n");
        sb.append("    fechaDeSolicitudDelAbonado: ").append(toIndentedString(fechaDeSolicitudDelAbonado)).append("\n");
        sb.append("    porcentajeConsumoBonoCO: ").append(toIndentedString(porcentajeConsumoBonoCO)).append("\n");
        sb.append("    prodRelacionadoCO: ").append(toIndentedString(prodRelacionadoCO)).append("\n");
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
