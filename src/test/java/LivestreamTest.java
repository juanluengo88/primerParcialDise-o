import java.util.List;
import org.example.Canal;
import org.example.Categoria;
import org.example.Mensaje;
import org.example.MuestraDeApoyo;
import org.example.RepositorioCanales;
import org.example.Transmision;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class LivestreamTest {

  RepositorioCanales repositorioCanales;
  Canal canal;
  Categoria categoria;
  List<Categoria> categorias;

  @BeforeEach
  public void setUp(){
    repositorioCanales = RepositorioCanales.getInstancia();
    canal = new Canal("Canal");
    categoria = mock(Categoria.class);
    categorias = List.of(categoria);
  }

  @Test
  public void usuarioPuedeCrearUnCanal(){
    repositorioCanales.addCanal(canal);
    assertTrue(repositorioCanales.listarCanales().contains(canal));
  }

  @Test
  public void administradorPuedeIniciarYFinalizarTransmision(){
    canal.iniciarTransmision("test",categorias);
    assertTrue(canal.transmitiendo());
    canal.detenerTransmision();
    assertFalse(canal.transmitiendo());
  }


  @Test
  public void listarTransmisionesEnCurso(){
    repositorioCanales.addCanal(canal);
    Transmision transmisionEnCurso = canal.iniciarTransmision("test",categorias);
    assertTrue(repositorioCanales.listarTransmisionesEnCurso().contains(transmisionEnCurso));
  }

  @Test
  public void listarTransmisionesHistoricasDeUnCanal(){
    Transmision transmision = canal.iniciarTransmision("test",categorias);
    canal.detenerTransmision();
    assertTrue(canal.listarTransmisionesHistoricas().contains(transmision));
  }

  @Test
  public void puedoSuscribirmeAUnCanalYPuedoDarMuestraDeApoyo(){
    Canal suscriptor = new Canal("Suscriptor");
    canal.suscribir(suscriptor);
    assertTrue(canal.getSuscriptores().contains(suscriptor));
    MuestraDeApoyo muestraDeApoyo = new MuestraDeApoyo(5);
    canal.recibirMuestraDeApoyo(muestraDeApoyo);
    assertTrue(canal.getMuestrasDeApoyo().contains(muestraDeApoyo));
  }

  @Test
  public void noSePermiteDarMuestraDeApoyoInvalidas() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new MuestraDeApoyo(11)
    );
  }

  @Test
  public void unaPersonaRegistradaDeseaUnirseAunaTransmision(){
    Canal personaRegistrada = new Canal("PersonaRegistrada");
    repositorioCanales.addCanal(personaRegistrada);
    canal.iniciarTransmision("test",categorias);
    canal.getTransmisionEnCurso().addVisualizador(personaRegistrada);
    assertTrue(canal.getTransmisionEnCurso().getVisualizadores().contains(personaRegistrada));
  }

  @Test
  public void unaPersonaRegistradaMandaYveMensajesDelChat(){
    Canal juanceto01 = new Canal("PersonaRegistrada");
    repositorioCanales.addCanal(juanceto01);
    Transmision transmision = canal.iniciarTransmision("test",categorias);
    transmision.addVisualizador(juanceto01);
    Mensaje mensaje = new Mensaje("esos auris de virgo momo", juanceto01);
    transmision.addChat(mensaje);
    assertTrue(transmision.getChat().contains(mensaje));
  }
  
}
