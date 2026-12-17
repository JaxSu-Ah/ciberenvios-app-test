package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<Boolean> estaEnPantalla() {
        return Visibility.of(LoginPage.BTN_INGRESAR).describedAs("si la app sigue en el login");
    }

    public static Question<String> mensajeError() {
        return Question.about("el mensaje de error en el login").answeredBy(actor -> {
            if (Visibility.of(LoginPage.ERR_USUARIO).answeredBy(actor)) {
                return Text.of(LoginPage.ERR_USUARIO).answeredBy(actor);
            }
            if (Visibility.of(LoginPage.ERR_CLAVE).answeredBy(actor)) {
                return Text.of(LoginPage.ERR_CLAVE).answeredBy(actor);
            }
            if (Visibility.of(LoginPage.ERR_LOGIN).answeredBy(actor)) {
                return Text.of(LoginPage.ERR_LOGIN).answeredBy(actor);
            }
            return "";
        });
    }
}
