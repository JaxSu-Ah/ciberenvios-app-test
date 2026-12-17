package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ConstanciaPage {

    public static final Target LBL_ENVIO_REGISTRADO = Target.the("título envío registrado")
            .located(AppiumBy.id("lbl_envio_registrado"));

    public static final Target LBL_CODIGO = Target.the("código del envío en la constancia")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target LBL_MONTO = Target.the("monto en la constancia")
            .located(AppiumBy.id("lbl_monto"));

    public static final Target BTN_VER_ENVIO = Target.the("botón ver envío")
            .located(AppiumBy.id("btn_ver_envio"));

    public static final Target BTN_IR_INICIO = Target.the("botón ir al inicio")
            .located(AppiumBy.id("btn_ir_inicio"));
}
