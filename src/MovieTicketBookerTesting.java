import javax.swing.JFrame;

public class MovieTicketBookerTesting extends JFrame{
	
	
	MovieTicketBookerTesting(){
		//Setting up the frame for movie ticket booker
		this.setTitle("Movie Ticket Booker");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().add(new MovieTicketBooker());
        this.setSize(800, 1200);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
	}

}