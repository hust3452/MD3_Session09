package ra.demo.Model;


import lombok.*;

import javax.persistence.*;

@Entity
@Builder
@Table(name="seeds")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Seed {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
            private int seedId;
            private String seedName;
            private int seedQuatity;
            @ManyToOne
            @JoinColumn(name = "cateId")
            private Categories category;
}


