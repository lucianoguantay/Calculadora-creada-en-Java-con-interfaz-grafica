
package igu;
import logica.CalcularExpresion;
import javax.swing.ImageIcon;
import javax.swing.Icon;

public class JFramePrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JFramePrincipal.class.getName());
    
    public JFramePrincipal() {
        initComponents();
        Icon wosEsperando = new ImageIcon(new ImageIcon (getClass().getResource("/icons/wositoEsperando.jpg")).getImage()
        .getScaledInstance(label.getWidth(), label.getHeight(), 0));
        label.setIcon(wosEsperando);
        /*// 1. Obtenemos la imagen gigante que NetBeans le puso a tu Label
        javax.swing.ImageIcon iconoOriginal = (javax.swing.ImageIcon) label.getIcon();
        // 2. La achicamos. Cambiá el 50 y 50 por el ancho y alto en píxeles que quieras que tenga
        java.awt.Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(200, 500, java.awt.Image.SCALE_SMOOTH);
        // 3. Le volvemos a poner la imagen ya achicada al Label
        label.setIcon(new javax.swing.ImageIcon(imagenEscalada));*/
    }
    private void escribirEnPantalla(String texto) {
        String actual = PantallaCalcu.getText();
        if (actual.equals("SYNTAX ERROR") || actual.equals("ERROR MATEMATICO")) {
            PantallaCalcu.setText(texto);
        } else {
            PantallaCalcu.setText(actual + texto);
        }
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        PanelResultados = new javax.swing.JPanel();
        PantallaCalcu = new javax.swing.JTextField();
        BotonPunto = new javax.swing.JButton();
        Boton1 = new javax.swing.JButton();
        Boton2 = new javax.swing.JButton();
        botonSuma = new javax.swing.JButton();
        Boton4 = new javax.swing.JButton();
        Boton5 = new javax.swing.JButton();
        Boton6 = new javax.swing.JButton();
        BotonProducto = new javax.swing.JButton();
        Boton7 = new javax.swing.JButton();
        Boton8 = new javax.swing.JButton();
        Boton9 = new javax.swing.JButton();
        BotonDivision = new javax.swing.JButton();
        BotonPotencia = new javax.swing.JButton();
        boton0 = new javax.swing.JButton();
        Boton3 = new javax.swing.JButton();
        botonIgual = new javax.swing.JButton();
        botonResta = new javax.swing.JButton();
        botonBorrar = new javax.swing.JButton();
        botonEliminar = new javax.swing.JButton();
        botonRaizCuadrada = new javax.swing.JButton();
        label = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setForeground(new java.awt.Color(0, 0, 0));

        PanelResultados.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        PanelResultados.setName("PanelResultados"); // NOI18N

        PantallaCalcu.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        PantallaCalcu.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        PantallaCalcu.setToolTipText("");
        PantallaCalcu.addActionListener(this::PantallaCalcuActionPerformed);

        javax.swing.GroupLayout PanelResultadosLayout = new javax.swing.GroupLayout(PanelResultados);
        PanelResultados.setLayout(PanelResultadosLayout);
        PanelResultadosLayout.setHorizontalGroup(
            PanelResultadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelResultadosLayout.createSequentialGroup()
                .addContainerGap(57, Short.MAX_VALUE)
                .addComponent(PantallaCalcu, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        PanelResultadosLayout.setVerticalGroup(
            PanelResultadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelResultadosLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(PantallaCalcu, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        BotonPunto.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BotonPunto.setText(".");
        BotonPunto.addActionListener(this::BotonPuntoActionPerformed);

        Boton1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton1.setText("1");
        Boton1.addActionListener(this::Boton1ActionPerformed);

        Boton2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton2.setText("2");
        Boton2.addActionListener(this::Boton2ActionPerformed);

        botonSuma.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        botonSuma.setText("+");
        botonSuma.addActionListener(this::botonSumaActionPerformed);

        Boton4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton4.setText("4");
        Boton4.addActionListener(this::Boton4ActionPerformed);

        Boton5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton5.setText("5");
        Boton5.addActionListener(this::Boton5ActionPerformed);

        Boton6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton6.setText("6");
        Boton6.addActionListener(this::Boton6ActionPerformed);

        BotonProducto.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BotonProducto.setText("*");
        BotonProducto.addActionListener(this::BotonProductoActionPerformed);

        Boton7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton7.setText("7");
        Boton7.addActionListener(this::Boton7ActionPerformed);

        Boton8.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton8.setText("8");
        Boton8.addActionListener(this::Boton8ActionPerformed);

        Boton9.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton9.setText("9");
        Boton9.addActionListener(this::Boton9ActionPerformed);

        BotonDivision.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BotonDivision.setText("/");
        BotonDivision.addActionListener(this::BotonDivisionActionPerformed);

        BotonPotencia.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BotonPotencia.setText("X²");
        BotonPotencia.addActionListener(this::BotonPotenciaActionPerformed);

        boton0.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        boton0.setText("0");
        boton0.addActionListener(this::boton0ActionPerformed);

        Boton3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Boton3.setText("3");
        Boton3.addActionListener(this::Boton3ActionPerformed);

        botonIgual.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        botonIgual.setText("=");
        botonIgual.addActionListener(this::botonIgualActionPerformed);

        botonResta.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        botonResta.setText("-");
        botonResta.addActionListener(this::botonRestaActionPerformed);

        botonBorrar.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        botonBorrar.setText("C");
        botonBorrar.addActionListener(this::botonBorrarActionPerformed);

        botonEliminar.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        botonEliminar.setText("AC");
        botonEliminar.addActionListener(this::botonEliminarActionPerformed);

        botonRaizCuadrada.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        botonRaizCuadrada.setText("√");
        botonRaizCuadrada.addActionListener(this::botonRaizCuadradaActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PanelResultados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(BotonPotencia, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(botonRaizCuadrada, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(Boton7, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(Boton8, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(boton0, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BotonPunto, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(Boton1, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Boton4, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(27, 27, 27)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(Boton2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Boton5, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(24, 24, 24)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Boton6, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Boton9, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Boton3, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonIgual, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botonSuma, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BotonProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BotonDivision, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonResta, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(PanelResultados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonPotencia, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonRaizCuadrada, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Boton7, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Boton8, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Boton9, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonDivision, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Boton4, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Boton5, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Boton6, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Boton1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Boton2, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Boton3, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(botonResta, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonPunto, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonSuma, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(boton0, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonIgual, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(label, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(label, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Boton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton1ActionPerformed
        escribirEnPantalla("1");
    }//GEN-LAST:event_Boton1ActionPerformed

    private void Boton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton2ActionPerformed
        escribirEnPantalla("2");
    }//GEN-LAST:event_Boton2ActionPerformed

    private void botonSumaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonSumaActionPerformed
        escribirEnPantalla("+");
    }//GEN-LAST:event_botonSumaActionPerformed

    private void Boton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton4ActionPerformed
        escribirEnPantalla("4");
    }//GEN-LAST:event_Boton4ActionPerformed

    private void Boton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton5ActionPerformed
        escribirEnPantalla("5");
    }//GEN-LAST:event_Boton5ActionPerformed

    private void Boton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton6ActionPerformed
        escribirEnPantalla("6");
    }//GEN-LAST:event_Boton6ActionPerformed

    private void BotonProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonProductoActionPerformed
        escribirEnPantalla("*");
    }//GEN-LAST:event_BotonProductoActionPerformed

    private void Boton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton7ActionPerformed
        escribirEnPantalla("7");
    }//GEN-LAST:event_Boton7ActionPerformed

    private void Boton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton8ActionPerformed
        escribirEnPantalla("8");
    }//GEN-LAST:event_Boton8ActionPerformed

    private void Boton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton9ActionPerformed
        escribirEnPantalla("9");
    }//GEN-LAST:event_Boton9ActionPerformed

    private void BotonDivisionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonDivisionActionPerformed
        escribirEnPantalla("/");
    }//GEN-LAST:event_BotonDivisionActionPerformed

    private void BotonPotenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonPotenciaActionPerformed
        escribirEnPantalla("²");
    }//GEN-LAST:event_BotonPotenciaActionPerformed

    private void boton0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton0ActionPerformed
        escribirEnPantalla("0");     
    }//GEN-LAST:event_boton0ActionPerformed

    private void PantallaCalcuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PantallaCalcuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PantallaCalcuActionPerformed

    private void Boton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Boton3ActionPerformed
        escribirEnPantalla("3");
    }//GEN-LAST:event_Boton3ActionPerformed

    private void botonIgualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonIgualActionPerformed
        try {
            String textPantalla = PantallaCalcu.getText();
            textPantalla = textPantalla.replace("²","^2");
            double resultadoPantalla = CalcularExpresion.resultado(textPantalla);             //Intento realizar la operacion, si hay error =>catch 
            if (Double.isNaN(resultadoPantalla) || Double.isInfinite(resultadoPantalla)) {                  //Revisa errores matematicos o divisio por cero
                PantallaCalcu.setText("ERROR MATEMATICO");
                Icon pelotudo = new ImageIcon(new ImageIcon (getClass().getResource("/icons/pelotudo.jpg")).getImage()
        .getScaledInstance(label.getWidth(), label.getHeight(), 0));
                label.setIcon(pelotudo);
            }else{
                PantallaCalcu.setText(String.valueOf(resultadoPantalla));                     //Devuele el resultado
                Icon wosFeliz = new ImageIcon(new ImageIcon (getClass().getResource("/icons/wosFeliz.jpg")).getImage()
        .getScaledInstance(label.getWidth(), label.getHeight(), 0));
                label.setIcon(wosFeliz);
            }
        }catch (Exception e) {
            PantallaCalcu.setText("SYNTAX ERROR");
            Icon wosTriste = new ImageIcon(new ImageIcon (getClass().getResource("/icons/wositoTriste.jpg")).getImage()
        .getScaledInstance(label.getWidth(), label.getHeight(), 0));
            label.setIcon(wosTriste);
        }  
    }//GEN-LAST:event_botonIgualActionPerformed

    private void botonRestaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRestaActionPerformed
        escribirEnPantalla("-");
    }//GEN-LAST:event_botonRestaActionPerformed

    private void botonBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonBorrarActionPerformed
        PantallaCalcu.setText("");
        Icon wosEsperando = new ImageIcon(new ImageIcon (getClass().getResource("/icons/wositoEsperando.jpg")).getImage()
        .getScaledInstance(label.getWidth(), label.getHeight(), 0));
        label.setIcon(wosEsperando);
    }//GEN-LAST:event_botonBorrarActionPerformed

    private void botonEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonEliminarActionPerformed
        String text = PantallaCalcu.getText();
        if (!text.isEmpty()){
            PantallaCalcu.setText(text.substring(0,text.length()-1));           //FUNCIONA COMO EL SLICE DE PYTHON
        }
        //METODO LU
        /*String text = PantallaCalcu.getText();
        String newText = "";
        for (int i=0;i<text.length()-1;++i){
            newText = newText + text.charAt(i);
        }
        PantallaCalcu.setText(newText);*/
    }//GEN-LAST:event_botonEliminarActionPerformed

    private void BotonPuntoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonPuntoActionPerformed
        escribirEnPantalla(".");
    }//GEN-LAST:event_BotonPuntoActionPerformed

    private void botonRaizCuadradaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRaizCuadradaActionPerformed
        escribirEnPantalla("√(");    
    }//GEN-LAST:event_botonRaizCuadradaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Boton1;
    private javax.swing.JButton Boton2;
    private javax.swing.JButton Boton3;
    private javax.swing.JButton Boton4;
    private javax.swing.JButton Boton5;
    private javax.swing.JButton Boton6;
    private javax.swing.JButton Boton7;
    private javax.swing.JButton Boton8;
    private javax.swing.JButton Boton9;
    private javax.swing.JButton BotonDivision;
    private javax.swing.JButton BotonPotencia;
    private javax.swing.JButton BotonProducto;
    private javax.swing.JButton BotonPunto;
    private javax.swing.JPanel PanelResultados;
    private javax.swing.JTextField PantallaCalcu;
    private javax.swing.JButton boton0;
    private javax.swing.JButton botonBorrar;
    private javax.swing.JButton botonEliminar;
    private javax.swing.JButton botonIgual;
    private javax.swing.JButton botonRaizCuadrada;
    private javax.swing.JButton botonResta;
    private javax.swing.JButton botonSuma;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel label;
    // End of variables declaration//GEN-END:variables
}
