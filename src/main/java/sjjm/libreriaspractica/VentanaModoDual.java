/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sjjm.libreriaspractica;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

public class VentanaModoDual {

    private static boolean esModoOscuro = false;

    public static void main(String[] args) {
        // Es crucial configurar el Look and Feel primero
        // Iniciamos con el modo claro
        FlatLightLaf.setup();

        // Creamos la GUI en el Hilo de Despacho de Eventos (EDT)
        SwingUtilities.invokeLater(() -> {
            
            // 1. Crear el Frame (Ventana)
            JFrame frame = new JFrame("Mi Ventana con FlatLaf");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 200);

            // 2. Crear panel y botones
            JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
            
            JButton botonCambiarModo = new JButton("Cambiar a Modo Oscuro");
            JButton botonOtro = new JButton("Otro Botón");

            // 3. Añadir lógica al botón de cambio de modo
            botonCambiarModo.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        if (esModoOscuro) {
                            // Cambiar a modo claro
                            FlatLightLaf.setup();
                            botonCambiarModo.setText("Cambiar a Modo Oscuro");
                            esModoOscuro = false;
                        } else {
                            // Cambiar a modo oscuro
                            FlatDarkLaf.setup();
                            botonCambiarModo.setText("Cambiar a Modo Claro");
                            esModoOscuro = true;
                        }
                        
                        // Actualizar la UI de todos los componentes
                        SwingUtilities.updateComponentTreeUI(frame);
                        
                    } catch (Exception ex) {
                        System.err.println("Falló al inicializar el Look and Feel");
                    }
                }
            });

            // 4. Añadir componentes al panel y el panel al frame
            panel.add(botonCambiarModo);
            panel.add(botonOtro);
            frame.add(panel);

            // 5. Hacer visible el frame
            frame.setLocationRelativeTo(null); // Centrar en pantalla
            frame.setVisible(true);
        });
    }
}