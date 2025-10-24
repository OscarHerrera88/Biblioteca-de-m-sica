
package Administrador;

import com.mysql.cj.jdbc.Driver;
import java.awt.Color;
import java.sql. *;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import javax.swing.table.DefaultTableModel;


public class Biblioteca extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Biblioteca.class.getName());

    public static final String url="jdbc:mysql://localhost:3306/biblioteca";
    public static final String user="root";
    public static final String password="Oscar1032404916";
    DefaultTableModel modelo;
    
            
    public Biblioteca() {
        initComponents();
        this.setLocationRelativeTo(null);
        
        modelo = new DefaultTableModel();
        modelo.addColumn("id");
        modelo.addColumn("Titulo");
        modelo.addColumn("Artista");
        modelo.addColumn("Genero");
        
        mostrarDatos();
       
        
    }
    public void limpiarFormulario() {
    jtTitulo.setText("");
    jtArtista.setText("");
    jtGenero.setText("");
    jdId.setText("");
}

    public void mostrarDatos(){
    Connection conexion =null;
    PreparedStatement ps =null;
    ResultSet rs = null;
    
        try {
            conexion = DriverManager.getConnection(url,user,password);
            
             String sql = "select id,titulo,artista,genero FROM artistas;";
             ps = conexion.prepareStatement(sql);
             rs =ps.executeQuery();
             
             modelo.setRowCount(0);

             while(rs.next()){
                 int id = rs.getInt("id");
                 String titulo = rs.getString("titulo");
                 String artista = rs.getString("artista");
                 String genero = rs.getString("genero");
                 
                 
                 modelo.addRow(new Object[]{id,titulo,artista,genero});
             }
             
             jtDatos.setModel(modelo);
             rs.close();
             ps.close();
             conexion.close();
            
        } catch (Exception ex) {
           
            System.out.println("Error al conectar a la base de datos "+ex.getMessage());
            
        }
    
    }
    
    public Connection getConnection(){
         Connection conexion = null;
         try {
             //Class.forName("com.mysql.jdbc.Driver"); //clase que se usaba para conectarse a la API para conectar a MYsql
             conexion = (Connection) DriverManager.getConnection(url,user,password);
             
             JOptionPane.showMessageDialog(null, "Conexion exitosa");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexion"+e);
        }
         return conexion;
    }  
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Contenedor = new javax.swing.JPanel();
        vistaDatos = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtDatos = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        vistaIngreso = new javax.swing.JPanel();
        titulo = new javax.swing.JLabel();
        fondo = new javax.swing.JLabel();
        jlId = new javax.swing.JLabel();
        jlTitulo = new javax.swing.JLabel();
        jlArtista = new javax.swing.JLabel();
        jlGenero = new javax.swing.JLabel();
        jdId = new javax.swing.JTextField();
        jtTitulo = new javax.swing.JTextField();
        jtArtista = new javax.swing.JTextField();
        jtGenero = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        Contenedor.setBackground(new java.awt.Color(255, 255, 255));
        Contenedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        vistaDatos.setBackground(new java.awt.Color(242, 12, 12));

        jtDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Id", "Titulo", "Artista", "Genero"
            }
        ));
        jScrollPane1.setViewportView(jtDatos);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("REGISTRO DE DATOS");

        javax.swing.GroupLayout vistaDatosLayout = new javax.swing.GroupLayout(vistaDatos);
        vistaDatos.setLayout(vistaDatosLayout);
        vistaDatosLayout.setHorizontalGroup(
            vistaDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vistaDatosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 198, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(vistaDatosLayout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        vistaDatosLayout.setVerticalGroup(
            vistaDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, vistaDatosLayout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        Contenedor.add(vistaDatos, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 210, 290));

        vistaIngreso.setBackground(new Color(255,255,255,1));

        titulo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        titulo.setText("Biblioteca musica");

        fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Recursos/desktop-wallpaper-black-and-white-music-black-and-white-music-png-cliparts-on-clipart-library-black-music.jpg"))); // NOI18N

        jlId.setText("Id:");

        jlTitulo.setText("Titulo:");

        jlArtista.setText("Artista:");

        jlGenero.setText("Genero:");

        jdId.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jdId.setEnabled(false);
        jdId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jdIdActionPerformed(evt);
            }
        });

        jtArtista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtArtistaActionPerformed(evt);
            }
        });

        btnAgregar.setBackground(new java.awt.Color(255, 0, 1));
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout vistaIngresoLayout = new javax.swing.GroupLayout(vistaIngreso);
        vistaIngreso.setLayout(vistaIngresoLayout);
        vistaIngresoLayout.setHorizontalGroup(
            vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addGroup(vistaIngresoLayout.createSequentialGroup()
                .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vistaIngresoLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(vistaIngresoLayout.createSequentialGroup()
                                .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jlTitulo)
                                    .addComponent(jlId)
                                    .addComponent(jlArtista))
                                .addGap(18, 18, 18)
                                .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jtArtista, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jdId, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(vistaIngresoLayout.createSequentialGroup()
                                .addComponent(jlGenero)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jtGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(vistaIngresoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(titulo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                        .addComponent(btnAgregar)))
                .addContainerGap())
        );
        vistaIngresoLayout.setVerticalGroup(
            vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vistaIngresoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(fondo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(titulo)
                    .addComponent(btnAgregar))
                .addGap(4, 4, 4)
                .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jlId)
                    .addComponent(jdId, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jlTitulo)
                    .addComponent(jtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jlArtista)
                    .addComponent(jtArtista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(vistaIngresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jlGenero)
                    .addComponent(jtGenero))
                .addContainerGap(33, Short.MAX_VALUE))
        );

        Contenedor.add(vistaIngreso, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 230, 290));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jdIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jdIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jdIdActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
       Connection conexion =  getConnection ();
       PreparedStatement ps = null;
       
       String sql = "insert into artistas (titulo,artista,genero) values (?,?,?);";
       
        try {
            ps = conexion.prepareStatement(sql);
            
            ps.setString(1, jtTitulo.getText());
            ps.setString(2, jtArtista.getText());
            ps.setString(3, jtGenero.getText());
            ps.executeUpdate();
            
            conexion.close();
            JOptionPane.showMessageDialog(null, "Artista guardado con exito");
            mostrarDatos(); 
            
            limpiarFormulario();
            
        } catch (Exception e) {
            System.out.println("Error..."+e);
            
        }
       
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void jtArtistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtArtistaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtArtistaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Biblioteca().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenedor;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JLabel fondo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jdId;
    private javax.swing.JLabel jlArtista;
    private javax.swing.JLabel jlGenero;
    private javax.swing.JLabel jlId;
    private javax.swing.JLabel jlTitulo;
    private javax.swing.JTextField jtArtista;
    private javax.swing.JTable jtDatos;
    private javax.swing.JTextField jtGenero;
    private javax.swing.JTextField jtTitulo;
    private javax.swing.JLabel titulo;
    private javax.swing.JPanel vistaDatos;
    private javax.swing.JPanel vistaIngreso;
    // End of variables declaration//GEN-END:variables
}
