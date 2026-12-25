package hello.jdbc.exception.basic;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.net.ConnectException;
import java.sql.SQLException;

public class CheckedAppTest {
    /**
     * Two main problems here!
     * 1. most of the problems are unrecoverable and most services and controllers can't solve these problems.
     * you should handle these problems in consistent(common) way.
     * log errors, then engineers must recognize ASAP!
     * Servlet Filter, Spring Interceptor, Controller Advice handle these problems!
     *
     * 2. Dependency to Exceptions.
     * Even though controller and service can't handle checked exceptions, they must declare 'throws' for those exceptions...
     */


    @Test
    void checked() {
        Controller controller = new Controller();
        Assertions.assertThatThrownBy(() -> controller.request())
                .isInstanceOf(Exception.class);
    }


    static class Controller {
        Service service = new Service();

        public void request() throws SQLException, ConnectException {
            service.logic();
        }

    }

    static class Service {
        Repository repository = new Repository();
        NetworkClient networkClient = new NetworkClient();

        public void logic() throws SQLException, ConnectException {
            repository.call();
            networkClient.call();
        }

    }

    static class NetworkClient {
        public void call() throws ConnectException {
            throw new ConnectException("Connection Error!");
        }
    }

    static class Repository {
        public void call() throws SQLException {
            throw new SQLException("Ex");
        }

    }



}
