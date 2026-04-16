
package exemplo_caixas_de_dialogo;

import javax.swing.JOptionPane;

public class Exemplo_caixas_de_dialogo {

    
    public static void main(String[] args) {
        _criacao_caixas();
    }
    
    public static void _criacao_caixas(){
        JOptionPane.showMessageDialog(
                null, 
                "Bem vindo ao sistema!");
        
       JOptionPane.showConfirmDialog(null, "confirme para");
    }

}
