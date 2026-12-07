import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public class PaymentReader extends BufferedReader {

    public PaymentReader(Reader reader) {
        super(reader);
    }

    @Override
    public void close() throws IOException {
        super.close();
        System.out.println("BufferedReader closed");
    }
}
