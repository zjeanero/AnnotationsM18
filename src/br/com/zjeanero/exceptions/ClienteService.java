package br.com.zjeanero.exceptions;

public class ClienteService {

    public static void consultarCliente(String codigo) throws ClienteNaoEncontrado2Excepton {
        try {
            ClienteDAO.consultarCliente(codigo);
        } catch (ClienteNaoEncontradoException e) {
            throw new ClienteNaoEncontrado2Excepton(e.getMessage(), e);
        }
    }
}


