package aplicacao;

import dados.BaseDados;

import java.io.*;

public class Persistencia {

    public void salvar(String nome, BaseDados base) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(nome + ".dat"))) {
            oos.writeObject(base);
        } catch (IOException e) {
            throw new IllegalArgumentException("Erro ao salvar: " + e.getMessage());
        }
    }

    public BaseDados carregar(String nome) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(nome + ".dat"))) {
            return (BaseDados) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalArgumentException("Erro ao carregar: " + e.getMessage());
        }
    }
}
