package model;

import java.sql.Date;

public class Pedido {
    private int id;
    private int clienteId;
    private Date date;

    public Pedido(int id, int clienteId, Date date) {
        this.id = id;
        this.clienteId = clienteId;
        this.date = date;
    }

    public Pedido(int clienteId, Date date) {
        this.clienteId = clienteId;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public Date getDate() {
        return date;
    }
}
