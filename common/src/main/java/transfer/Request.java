package transfer;

import java.io.Serializable;

public class Request implements Serializable {

    private Operacija operation;
    private Object data;

    public Request() {
    }

    public Request(Operacija operation, Object data) {
        this.operation = operation;
        this.data = data;
    }

    public Object getData() {
        return data;
    }

    public Operacija getOperation() {
        return operation;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public void setOperation(Operacija operation) {
        this.operation = operation;
    }

}
