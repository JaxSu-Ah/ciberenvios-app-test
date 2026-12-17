package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class Detalle {

    public static Question<String> estado() {
        return Text.of(DetallePage.LBL_ESTADO).describedAs("el estado del envío");
    }

    public static Question<String> codigo() {
        return Text.of(DetallePage.LBL_CODIGO).describedAs("el código del envío en el detalle");
    }

    public static Question<Boolean> mapaEstaVisible() {
        return Visibility.of(DetallePage.BLOQUE_MAPA).describedAs("si el mapa de la ruta está visible");
    }

    public static Question<String> mensajeErrorAnulacion() {
        return Text.of(DetallePage.ERR_ANULAR).describedAs("el mensaje de error al anular");
    }
}
