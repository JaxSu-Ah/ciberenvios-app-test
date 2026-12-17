package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {

    public static final Target SALUDO = Target.the("saludo de bienvenida")
            .located(AppiumBy.id("lbl_bienvenida"));

    public static final Target CAMPO_CODIGO = Target.the("campo código de envío")
            .located(AppiumBy.id("inp_codigo"));

    public static final Target BTN_RASTREAR = Target.the("botón rastrear")
            .located(AppiumBy.id("btn_rastrear"));

    public static final Target ERR_RASTREO = Target.the("mensaje de error de rastreo")
            .located(AppiumBy.id("err_rastreo"));

    public static final Target BTN_ENVIAR = Target.the("botón enviar paquete")
            .located(AppiumBy.id("btn_enviar"));
}
