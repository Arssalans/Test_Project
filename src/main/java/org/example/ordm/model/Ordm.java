package org.example.ordm.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="Ordm")
public class Ordm {

    @Column(name = "sino")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Sino;

    @Column(name="order_no")
    @Id
    private int Order_no;

    @Column(name="caddress")
    private String Caddress;

    @Column(name = "vaddress")
    private String Vaddress;

    @Column(name = "cname")
    private String Cname;

    @Column(name= "vname")
    private String Vname;

    @Column(name = "vaccount")
    private int Vaccount;

    @Column(name="caccount")
    private int Caccount;

    @Column(name="lno")
    private String Lno;

    @Column(name = "psino")
    private String Psino;

    @Column(name="pdetails")
    private String Pdetails;

}







