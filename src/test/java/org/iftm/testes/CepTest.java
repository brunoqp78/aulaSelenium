package org.iftm.testes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CepTest {
    private WebDriver driver;

    @BeforeEach
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    /**
     * Cenário de teste
     * Testar o site: https://www.achecep.com.br/
     * Verificar se cep correto retorna endereço correto.
     */
    @Test
    public void testarBuscaCepRetornaEnderecoCorreto(){
        //arrange
        String urlTestada = "https://www.achecep.com.br/";
        String tituloPaginaTestada = "Busca CEP Correios - Consulta e Pesquisa CEP das Ruas";

        //definir a página a ser testada
        driver.get(urlTestada);

        //assert
        assertEquals(urlTestada, driver.getCurrentUrl());
        assertEquals(tituloPaginaTestada, driver.getTitle());
    }

    /*
    @AfterEach
    public void exit(){
        driver.close();
    }
*/
}
