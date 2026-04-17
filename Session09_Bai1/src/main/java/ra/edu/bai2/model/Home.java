package ra.edu.bai2.model;

import jakarta.validation.constraints.NotBlank;

public class Home {
    private String id;
    private String guestName;

    public Home() {}

    public Home(String id, String guestName) {
        this.id = id;
        this.guestName = guestName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }
}
