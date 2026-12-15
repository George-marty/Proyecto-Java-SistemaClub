package com.example.control;
//Cruz Martin Jorge
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectarBase {
    Connection conexion;

    public ConectarBase(){
        this.conexion = null;
    }

    /*
    metodo para conectar el driver de java de sql el JDBC a la base de datos
    */
    public Connection conectar() {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = Configuracion.BBDD_DRIVER + "://" + Configuracion.BBDD_IP + ":"
                        + Configuracion.BBDD_PUERTO + "/" + Configuracion.BBDD_NOMBRE;
                        conexion = DriverManager.getConnection(url,Configuracion.BBDD_USUARIO,Configuracion.BBDD_PASSWORD);
                        System.out.println("Conexion establecida.");

        } catch (ClassNotFoundException | SQLException e){
            System.out.println("Error en la conexion "+ e);
        }
        return conexion;
    }
}
