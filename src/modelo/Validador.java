package modelo;

import excecao.DadosInvalidosException;

public class Validador {
    public static String obrigatorio(String campo, String valor) throws DadosInvalidosException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DadosInvalidosException(campo, "O campo " + campo + " é obrigatório.");
        }
        return valor.trim();
    }

    public static String digitos(String campo, String valor, int minimo, int maximo) throws DadosInvalidosException {
        String texto = obrigatorio(campo, valor);
        String soDigitos = "";
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isDigit(c)) {
                soDigitos = soDigitos + c;
            }
        }
        if (soDigitos.length() < minimo || soDigitos.length() > maximo) {
            String quantidade;
            if (minimo == maximo) {
                quantidade = "" + minimo;
            } else {
                quantidade = minimo + " a " + maximo;
            }
            throw new DadosInvalidosException(campo, "O campo " + campo + " deve ter " + quantidade + " dígitos.");
        }
        return soDigitos;
    }

    public static String placa(String valor) throws DadosInvalidosException {
        String texto = obrigatorio("placa", valor).toUpperCase();
        String p = "";
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                p = p + c;
            }
        }
        boolean valida = p.length() == 7
                && ehLetra(p.charAt(0)) && ehLetra(p.charAt(1)) && ehLetra(p.charAt(2))
                && Character.isDigit(p.charAt(3))
                && (ehLetra(p.charAt(4)) || Character.isDigit(p.charAt(4)))
                && Character.isDigit(p.charAt(5)) && Character.isDigit(p.charAt(6));
        if (!valida) {
            throw new DadosInvalidosException("placa", "Placa inválida: use o formato ABC1234 ou ABC1D23.");
        }
        return p;
    }

    private static boolean ehLetra(char c) {
        return c >= 'A' && c <= 'Z';
    }

    public static boolean contemTexto(String texto, String trecho) {
        if (trecho == null) {
            return true;
        }
        return texto.toLowerCase().contains(trecho.trim().toLowerCase());
    }

    public static String formatarCpf(String cpf) {
        if (cpf.length() != 11) {
            return cpf;
        }
        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-" + cpf.substring(9);
    }
}
