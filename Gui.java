import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;

public class Gui extends JFrame {
    // Intancição dos componentes necessários
    JLabel jlProteina = new JLabel("Proteína");
    JLabel jlAcompanhamentos = new JLabel("Acompanhamentos");
    JLabel jlTamanho = new JLabel("Tamanho");
    JLabel jlExtras = new JLabel("Serviços Extras");

    JTextField jtProteina = new JTextField();

    JButton jbLeft = new JButton("<<");
    JButton jbRight = new JButton(">>");
    JButton jbLeftExtra = new JButton("<<");
    JButton jbRightExtra = new JButton(">>");
    JButton jbFinalizar = new JButton("Finalizar Pedido");

    String[] opProteina = { "Frango", "Patinho", "Peixe", "Ovo" };
    JComboBox<String> jcProteina = new JComboBox<String>(opProteina);

    String[] opAcompanhamento = { "Arroz Integral", "Brócolis", "Batata Doce", "Purê" };
    JList<String> jliAcompanhamento;
    JList<String> jliAcompSelect;

    DefaultListModel<String> mAcompanhamento = new DefaultListModel<>();
    DefaultListModel<String> mAcompSelect = new DefaultListModel<>();

    String[] opTamanho = { "Pequena (300g)", "Média (500g)", "Grande (700g)" };
    JComboBox<String> jcTamanho = new JComboBox<String>(opTamanho);

    String[] opExtras = { "Tempero Extra", "Embalagem Térmica" };
    JList<String> jliExtras;
    JList<String> jliExtrasSelect;

    DefaultListModel<String> mExtras = new DefaultListModel<>();
    DefaultListModel<String> mExtrasSelect = new DefaultListModel<>();

    // Instanciação dos JPanel para melhor organização do layout
    JPanel painelProteina = new JPanel();
    JPanel painelProtSelect = new JPanel();
    JPanel painelAcomp = new JPanel();
    JPanel painelAcompSelect = new JPanel();
    JPanel painelTam = new JPanel();
    JPanel painelExtra = new JPanel();
    JPanel painelExtraSelect = new JPanel();
    JPanel painelFinalizar = new JPanel();

    public Gui() {
        super("Marmitas IFitness");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 600);
        setLayout(new GridLayout(8, 2));

        //Adição dos elementos no modelo lista acompanhamentos
        for (String acomp : opAcompanhamento) {
            mAcompanhamento.addElement(acomp);
        }

        //Definição de tamanho para as listas "JLists"
        jliAcompanhamento = new JList<String>(mAcompanhamento);
        jliAcompanhamento.setVisibleRowCount(3);
        jliAcompanhamento.setFixedCellWidth(85);
        jliAcompanhamento.setFixedCellHeight(18);

        jliAcompSelect = new JList<String>();
        jliAcompSelect.setVisibleRowCount(3);
        jliAcompSelect.setFixedCellWidth(85);
        jliAcompSelect.setFixedCellHeight(18);

        //Definição de conteúdo de cada painel
        painelProteina.setLayout(new FlowLayout());
        painelProteina.add(jlProteina);
        painelProteina.add(jcProteina);
        jcProteina.setSelectedIndex(0);

        painelProtSelect.setLayout(new FlowLayout());
        jtProteina.setPreferredSize(new Dimension(200, 25));
        jtProteina.setEnabled(false);
        jtProteina.setDisabledTextColor(Color.BLACK);
        painelProtSelect.add(jtProteina);
        jtProteina.setText("" + jcProteina.getSelectedItem());

        painelAcomp.setLayout(new FlowLayout());
        painelAcomp.add(new JScrollPane(jliAcompanhamento));
        painelAcomp.add(jbRight);

        painelAcompSelect.setLayout(new FlowLayout());
        painelAcompSelect.add(jbLeft);
        painelAcompSelect.add(new JScrollPane(jliAcompSelect));

        jlTamanho.setPreferredSize(new Dimension(100, 25));

        painelTam.setLayout(new FlowLayout());
        painelTam.add(jlTamanho);
        painelTam.add(jcTamanho);
        jcTamanho.setSelectedIndex(0);

        //Adição dos elementos no modelo lista extras
        for (String extr : opExtras) {
            mExtras.addElement(extr);
        }

        jliExtras = new JList<String>(mExtras);
        jliExtras.setVisibleRowCount(3);
        jliExtras.setFixedCellWidth(85);
        jliExtras.setFixedCellHeight(18);

        painelExtra.setLayout(new FlowLayout());
        painelExtra.add(new JScrollPane(jliExtras));
        painelExtra.add(jbRightExtra);

        jliExtrasSelect = new JList<String>();
        jliExtrasSelect.setVisibleRowCount(3);
        jliExtrasSelect.setFixedCellWidth(85);
        jliExtrasSelect.setFixedCellHeight(18);

        painelExtraSelect.setLayout(new FlowLayout());
        painelExtraSelect.add(jbLeftExtra);
        painelExtraSelect.add(new JScrollPane(jliExtrasSelect));

        jbFinalizar.setPreferredSize(new Dimension(200, 50));

        painelFinalizar.setLayout(new FlowLayout());
        painelFinalizar.add(jbFinalizar);

        // Adicionando todo o conteúdo na janela JFrame
        add(new JLabel("   DISPONÍVEL"));
        add(new JLabel("   NO PRATO"));
        add(painelProteina);
        add(painelProtSelect);
        add(new JLabel("Acompanhamentos"));
        add(new JLabel());
        add(painelAcomp);
        add(painelAcompSelect);
        add(painelTam);
        add(new JLabel());
        add(new JLabel("Serviços Extras"));
        add(new JLabel());
        add(painelExtra);
        add(painelExtraSelect);
        add(new JLabel());
        add(painelFinalizar);

        //Adição de eventos em cada botão
        jcProteina.addItemListener(new Eventos());
        jcTamanho.addItemListener(new Eventos());

        jbLeft.addActionListener(new Eventos());
        jbRight.addActionListener(new Eventos());
        jbLeftExtra.addActionListener(new Eventos());
        jbRightExtra.addActionListener(new Eventos());
        jbFinalizar.addActionListener(new Eventos());

    }

    private class Eventos implements ItemListener, ActionListener {

        @Override
        public void actionPerformed(ActionEvent ev) {
            List<String> selectAcomp;
            List<String> selecionaExtra;
            String proteina = "";
            String acomp = "";
            String tam = "";
            String extras = "";
            int acompSize, extra;

            //Definindo o evento que cada botão executa
            if (ev.getSource() == jbRight) {
                //Adiciona os itens selecionados no JList jliAcomp no  jliAcompSelect
                selectAcomp = jliAcompanhamento.getSelectedValuesList();

                for (int i = 0; i < selectAcomp.size(); i++) {
                    mAcompSelect.addElement(selectAcomp.get(i));
                    mAcompanhamento.removeElement(selectAcomp.get(i));
                }

                jliAcompSelect.setModel(mAcompSelect);
            }

            if (ev.getSource() == jbLeft) {
                //Adiciona os itens selecionados no JList jliAcompSelect no jliAcomp 
                selectAcomp = jliAcompSelect.getSelectedValuesList();

                for (int i = 0; i < selectAcomp.size(); i++) {
                    mAcompanhamento.addElement(selectAcomp.get(i));
                    mAcompSelect.removeElement(selectAcomp.get(i));
                }
            }

            if (ev.getSource() == jbRightExtra) {
                //Adiciona os itens selecionados no JList  jliExtras no jliExtrasSelect 
                selecionaExtra = jliExtras.getSelectedValuesList();

                for (int i = 0; i < selecionaExtra.size(); i++) {
                    mExtrasSelect.addElement(selecionaExtra.get(i));
                    mExtras.removeElement(selecionaExtra.get(i));
                }

                jliExtrasSelect.setModel(mExtrasSelect);
            }

            if (ev.getSource() == jbLeftExtra) {
                //Adiciona os itens selecionados no JList jliExtrasSelect no  jliExtras
                selecionaExtra = jliExtrasSelect.getSelectedValuesList();

                for (int i = 0; i < selecionaExtra.size(); i++) {
                    mExtras.addElement(selecionaExtra.get(i));
                    mExtrasSelect.removeElement(selecionaExtra.get(i));
                }
            }

            if (ev.getSource() == jbFinalizar) {
                // Mostra um resumo dos pratos no JOptionPane e disponibliza para um novo pedido
                proteina = jtProteina.getText();

                acompSize = mAcompSelect.getSize();

                for (int i = 0; i < acompSize; i++) {
                    acomp += mAcompSelect.getElementAt(i) + " ";
                }

                tam = (String) jcTamanho.getSelectedItem();

                extra = mExtrasSelect.getSize();

                for (int i = 0; i < extra; i++) {
                    extras += mExtrasSelect.getElementAt(i) + " ";
                }

                JOptionPane.showMessageDialog(null, "Prato: \n proteína: " + proteina + ",\n acompanhamentos: " + acomp
                        + ", \n tamanho: " + tam + ",\n extras: " + extras + " ");

                jcProteina.setSelectedIndex(0);
                jtProteina.setText("" + jcProteina.getSelectedItem());

                for (int i = 0; i < acompSize; i++) {
                    mAcompanhamento.addElement(mAcompSelect.getElementAt(i));
                    mAcompSelect.removeElement(mAcompSelect.getElementAt(i));
                }

                jcTamanho.setSelectedIndex(0);

                for (int i = 0; i < extra; i++) {
                    mExtras.addElement(mExtrasSelect.getElementAt(i));
                    mExtrasSelect.removeElement(mExtrasSelect.getElementAt(i));
                }

            }

        }

        @Override
        public void itemStateChanged(ItemEvent e) {
            // Pega o item selecionado nop jcProteina e escreve no textField jtProteina
            String proteina = (String) jcProteina.getSelectedItem();

            jtProteina.setText(proteina);

        }

    }
}
