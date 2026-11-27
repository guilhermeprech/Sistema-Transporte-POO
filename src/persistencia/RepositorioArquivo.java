package persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import excecao.ErroGravacaoException;
import excecao.ErroLeituraException;
import modelo.Empresa;

public class RepositorioArquivo {
    private File arquivo;

    public RepositorioArquivo() {
        this.arquivo = new File("dados" + File.separator + "transporte.dat");
    }

    public RepositorioArquivo(String caminho) {
        this.arquivo = new File(caminho);
    }

    public void salvar(Empresa empresa) throws ErroGravacaoException {
        try {
            File pasta = arquivo.getAbsoluteFile().getParentFile();
            if (!pasta.exists()) {
                pasta.mkdirs();
            }
            FileOutputStream fos = new FileOutputStream(arquivo);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(empresa);
            oos.close();
        } catch (IOException e) {
            throw new ErroGravacaoException(arquivo.getPath(), e);
        }
    }

    public Empresa carregar() throws ErroLeituraException {
        if (!arquivo.exists()) {
            return new Empresa();
        }
        try {
            FileInputStream fis = new FileInputStream(arquivo);
            ObjectInputStream ois = new ObjectInputStream(fis);
            Empresa empresa = (Empresa) ois.readObject();
            ois.close();
            return empresa;
        } catch (IOException e) {
            throw new ErroLeituraException(arquivo.getPath(), e);
        } catch (ClassNotFoundException e) {
            throw new ErroLeituraException(arquivo.getPath(), e);
        } catch (ClassCastException e) {
            throw new ErroLeituraException(arquivo.getPath(), e);
        }
    }
}
