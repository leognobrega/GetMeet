/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reuniao;

/**
 *
 * @author leogn
 */
public class Reuniao {

    public String nome;
    public String assunto;
    public String data;
    public String hora;

    public Reuniao(String nome, String assunto, String data, String hora) {
        this.nome = nome;
        this.assunto = assunto;
        this.data = data;
        this.hora = hora;
    }

    public String getNome() {
        return nome;
    }
    
    public String getAssunto(){
        return assunto;
    }

    public String getData() {
        return data;
    }

    public String getHora() {
        return hora;
    }

    @Override
    public String toString() {
        return nome + ": " + assunto + " - " + data + " às " + hora;
    }
}
