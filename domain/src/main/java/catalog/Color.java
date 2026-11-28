package catalog;

import common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Table(name = "colors")
public class Color extends BaseEntity {

    @Column(name = "name", nullable = false, length = 200)
    @Setter
    private String name;

    @Column(name = "hex_code", length = 9)
    @Setter
    private String hexCode;

    protected Color() {
    }

    public Color(String name, String hexCode) {
        this.name = name;
        this.hexCode = hexCode;
    }
}
