package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DetallePage {

    public static final Target BLOQUE_MAPA = Target.the("bloque del mapa de la ruta")
            .located(AppiumBy.id("bloque_mapa"));

    public static final Target LBL_ESTADO = Target.the("estado del envío")
            .located(AppiumBy.id("lbl_estado"));

    public static final Target LBL_CODIGO = Target.the("código del envío en el detalle")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target BTN_ANULAR = Target.the("botón anular envío")
            .located(AppiumBy.id("btn_anular"));

    public static final Target ERR_ANULAR = Target.the("mensaje de error de anulación")
            .located(AppiumBy.id("err_anular"));

    public static final Target BTN_ACEPTAR_DIALOGO = Target.the("botón aceptar del diálogo de anulación")
            .located(AppiumBy.id("android:id/button1"));
}
