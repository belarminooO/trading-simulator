import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Guarda e procura os traders no ficheiro XML
 */
public class TraderXml {
    private final File file;

    public TraderXml(File file) {
        this.file = file;
    }

    public Trader registar(String Nome, String N_Conta, String Senha) throws Exception {
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc;

        if (file.exists()) {
            doc = builder.parse(file);
        } else {
            doc = builder.newDocument();
            doc.appendChild(doc.createElement("traders"));
        }

        if (procurar(doc, N_Conta) != null) {
            throw new IllegalArgumentException("Ja existe uma conta com esse numero.");
        }

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        Element trader = doc.createElement("trader");
        trader.setAttribute("conta", N_Conta);
        trader.setAttribute("nome", Nome);
        trader.setAttribute("salt", Base64.getEncoder().encodeToString(salt));
        trader.setAttribute("senha", Base64.getEncoder().encodeToString(cifrar(Senha, salt)));
        trader.setAttribute("saldo", String.valueOf(conta.SALDO_INICIAL));
        trader.setAttribute("acoes", "0");
        doc.getDocumentElement().appendChild(trader);
        escrever(doc);

        return new Trader(Nome, N_Conta, new conta(conta.SALDO_INICIAL, 0));
    }

    /**
     * @return o trader, ou null se a conta ou a senha estiverem erradas
     */
    public Trader login(String N_Conta, String Senha) throws Exception {
        if (!file.exists()) {
            return null;
        }

        Element trader = procurar(ler(), N_Conta);

        if (trader == null) {
            return null;
        }

        byte[] salt = Base64.getDecoder().decode(trader.getAttribute("salt"));
        byte[] guardada = Base64.getDecoder().decode(trader.getAttribute("senha"));

        if (!MessageDigest.isEqual(guardada, cifrar(Senha, salt))) {
            return null;
        }

        conta Conta = new conta(Double.parseDouble(trader.getAttribute("saldo")),
                Integer.parseInt(trader.getAttribute("acoes")));
        return new Trader(trader.getAttribute("nome"), N_Conta, Conta);
    }

    public void guardarConta(Trader trader) throws Exception {
        Document doc = ler();
        Element elemento = procurar(doc, trader.getN_Conta());
        elemento.setAttribute("saldo", String.valueOf(trader.getConta().getSaldo()));
        elemento.setAttribute("acoes", String.valueOf(trader.getConta().getAcoes()));
        escrever(doc);
    }

    private static Element procurar(Document doc, String N_Conta) {
        NodeList traders = doc.getElementsByTagName("trader");
        for (int i = 0; i < traders.getLength(); i++) {
            Element trader = (Element) traders.item(i);
            if (trader.getAttribute("conta").equals(N_Conta)) {
                return trader;
            }
        }
        return null;
    }

    private static byte[] cifrar(String Senha, byte[] salt) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(Senha.toCharArray(), salt, 120000, 256);
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
    }

    private Document ler() throws Exception {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file);
    }

    private void escrever(Document doc) throws Exception {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.transform(new DOMSource(doc), new StreamResult(file));
    }
}
