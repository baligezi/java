
public class new8n {

    private String zm;

    public new8n() {
    }

    public new8n(String zm) {
        this.setZm(zm);
    }

    public void setZm(String zm) {
        if (zm == null) {
            this.zm = null;
        } else {
            this.zm = zm.toUpperCase();
        }
    }

    public String getZm() {
        return zm;
    }
}
