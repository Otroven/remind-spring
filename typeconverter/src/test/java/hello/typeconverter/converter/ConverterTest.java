package hello.typeconverter.converter;

import hello.typeconverter.type.IpPort;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class ConverterTest {

    @Test
    void stringToInteger() {
        StringToIntegerConverter stringToIntegerConverter = new StringToIntegerConverter();
        Integer result = stringToIntegerConverter.convert("10");

        assertThat(result).isEqualTo(10);
    }

    @Test
    void integerToString() {
        IntegerToStringConverter converter = new IntegerToStringConverter();
        String string = converter.convert(10);

        assertThat(string).isEqualTo("10");
    }

    @Test
    void stringToIpPort() {
        ipPortToStringConverter converter = new ipPortToStringConverter();
        IpPort ip = new IpPort("127.0.0.1", 8080);

        String result = converter.convert(ip);

        assertThat(result).isEqualTo("127.0.0.1:8080");
    }

    @Test
    void ipPortToString() {
        StringToIpPortConverter converter = new StringToIpPortConverter();
        IpPort result = converter.convert("127.0.0.1:8080");

        assertThat(result).isEqualTo(new IpPort("127.0.0.1", 8080));

    }
}
