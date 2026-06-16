//Import used necessary packages/classes/interfaces
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Timer;
import java.util.TimerTask;

public class MovieTicketBooker extends JPanel implements ItemListener {
	
	//Create movies names and combobox to choose those movies from
    String[] movie = {"John Wick Chapter 4", "Avatar 2: The Way of Water", "Puss in Boots: The Last Wish", "Everything Everywhere All At Once", "Top Gun: Maverick", "The Batman"};
    JComboBox<String> comboBox = new JComboBox<>(movie);//Combobox for movie titles
    ImageIcon[] imageArray = new ImageIcon[6];
    ImageIcon currentImage;
    String movieName = "John Wick Chapter 4";//Default movie name

    //Create graphic components for frame
    JPanel comboBoxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    JPanel textBoxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    JPanel textAndComboBoxPanel = new JPanel(new BorderLayout());
    JPanel posterPanel = new JPanel(new BorderLayout());
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    JLabel selectMovieLabel = new JLabel("Select a movie", SwingConstants.CENTER);//Forcing centered labels

    public MovieTicketBooker() {
        setLayout(new BorderLayout());
        
        //Formatting the components
        comboBoxPanel.add(comboBox, BorderLayout.CENTER);
        textBoxPanel.add(selectMovieLabel, BorderLayout.CENTER);
        textAndComboBoxPanel.add(selectMovieLabel, BorderLayout.NORTH);
        textAndComboBoxPanel.add(comboBoxPanel, BorderLayout.CENTER);
        add(textAndComboBoxPanel, BorderLayout.NORTH);
        comboBox.addItemListener(this);
        
        //Setting movie posters for different movies at different image array positions
        imageArray[0] = new ImageIcon(getClass().getResource("/resources/jw.jpg"));
        imageArray[1] = new ImageIcon(getClass().getResource("/resources/avatar2.png"));
        imageArray[2] = new ImageIcon(getClass().getResource("/resources/pib.jpg"));
        imageArray[3] = new ImageIcon(getClass().getResource("/resources/eeaao.jpg"));
        imageArray[4] = new ImageIcon(getClass().getResource("/resources/topgunmav.jpg"));
        imageArray[5] = new ImageIcon(getClass().getResource("/resources/batman.jpg"));
        currentImage = imageArray[0];//Default movie poster

        //Adding movie poster
        posterPanel.add(new JLabel(currentImage), BorderLayout.CENTER);
        add(posterPanel, BorderLayout.CENTER);
        
        //Creating and adding movie select button for when the user has chosen their desired movie
        JButton selectMovieButton = new JButton("Select movie");
        buttonPanel.add(selectMovieButton);
        add(buttonPanel, BorderLayout.SOUTH);
        //Making the select button take the user to the seat selection frame
        selectMovieButton.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent e) {
        		new SeatSelectionFrame();
        	}
        	
        });
        
    }
    
    //Override current movie posters to match the current selected movie
    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            String selected = (String) comboBox.getSelectedItem();
            switch (selected) {
                case "John Wick Chapter 4":
                    currentImage = imageArray[0];
                    movieName = "John Wick Chapter 4";
                    break;
                case "Avatar 2: The Way of Water":
                    currentImage = imageArray[1];
                    movieName = "Avatar 2: The Way of Water";
                    break;
                case "Puss in Boots: The Last Wish":
                    currentImage = imageArray[2];
                    movieName = "Puss in Boots: The Last Wish";
                    break;
                case "Everything Everywhere All At Once":
                    currentImage = imageArray[3];
                    movieName = "Everything Everywhere All At Once";
                    break;
                case "Top Gun: Maverick":
                    currentImage = imageArray[4];
                    movieName = "Top Gun: Maverick";
                    break;
                case "The Batman":
                    currentImage = imageArray[5];
                    movieName = "The Batman";
                    break;
            }
            posterPanel.removeAll();
            posterPanel.add(new JLabel(currentImage), BorderLayout.CENTER);
            revalidate();//Confirms changed movie posters, also calls repaint() in of itself to ensure correct display of movie poster
        }
    }
     
    //New seat selection frame to select seats for movie
    private class SeatSelectionFrame extends JFrame{
    	
    	//Create components for frame
    	JCheckBox[][]seatCheckboxes;
    	JButton screenButton = new JButton("Screen");
    	JButton back = new JButton("Back");
    	JButton next = new JButton("Next");
    	JLabel selectSeatLabel = new JLabel("Select seat(s) for " + movieName, SwingConstants.CENTER);
    	
    	public SeatSelectionFrame() {
    		
    		//Creating button, panels, and seat options in the form of checkboxes
    		setTitle("Seat Selector");
    		JFrame f = new JFrame();
    		JPanel p = new JPanel(new BorderLayout());
    		JPanel bnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    		seatCheckboxes = new JCheckBox[5][5];

    		//Seat panel using for loop to create seats checkboxes with names
    		JPanel seatPanel = new JPanel(new GridLayout(5, 5));
    		String[] rows = {"E", "D", "C", "B", "A"};
    		for (int row = 0; row < 5; row++) {
                for (int col = 1; col <= 5; col++) {
                    String seatName = rows[row] + col;
                    JCheckBox checkbox = new JCheckBox(seatName);
                    seatPanel.add(checkbox);
                    seatCheckboxes[row][col-1] = checkbox;
                }
            }
    		//Making the "back" button go back to the previous screen by disposing the current one		
    		back.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    f.dispose();
                }
            });
    		
    		//Adding everything to the panel and frame plus formatting layouts
            pack();
            bnPanel.add(back);
            bnPanel.add(next);
            add(seatPanel, BorderLayout.CENTER);
            p.add(screenButton, BorderLayout.NORTH);
            p.add(seatPanel, BorderLayout.CENTER);
            
            //Setting up the frame
            f.add(p, BorderLayout.CENTER);
            f.add(bnPanel, BorderLayout.SOUTH);
            f.add(selectSeatLabel, BorderLayout.NORTH);
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.setSize(500, 900);
            f.setVisible(true);
            f.setLocationRelativeTo(null);

            //Making "next" button take the user to payment select frame to choose their method of payment as well as confirm their movie
            next.addActionListener(new ActionListener(){
            	public void actionPerformed(ActionEvent e) {
            		new paymentSelect(currentImage);
            	}
            	
            });
        }
    }

    protected class paymentSelect extends JFrame{
    	public paymentSelect(ImageIcon currentimage) {
 
    		//Creating frame and manage frame properties
    		JFrame f = new JFrame();
            f.setTitle("Payment Selection Screen");
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.setSize(1000, 1170);
            f.setLocationRelativeTo(null);
            f.setVisible(true);

            //Creating movie poster panel for the user to confirm their movie choice
            JPanel moviePanel = new JPanel();
            moviePanel.setLayout(new BoxLayout(moviePanel, BoxLayout.PAGE_AXIS));
            JLabel movieLabel = new JLabel(currentimage);
            
            
            movieLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            moviePanel.add(Box.createRigidArea(new Dimension(0, 10)));//Ensure that the movie poster doesn't go anywhere if resized
            moviePanel.add(movieLabel);
            moviePanel.add(Box.createVerticalGlue());//Make sure that poster is centered within panel
            
            f.add(moviePanel, BorderLayout.WEST);//Add poster to the left side

            //Creating right side components for user to confirm movie name and select payment method
            JPanel infoPanel = new JPanel();
            infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.PAGE_AXIS));
            JLabel ConfirmLabel = new JLabel("Confirm movie");
            JLabel movieNameLabel = new JLabel("Movie: " + movieName);
            JLabel paymentLabel = new JLabel("Please select your payment method");
            
            //Adding the buttons and label into panel and setting where it is
            infoPanel.add(ConfirmLabel);
            infoPanel.add(movieNameLabel);
            infoPanel.add(paymentLabel);
            ConfirmLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            movieNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            paymentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            
            //Creating radio buttons for payment method selection
            JRadioButton promptPayButton = new JRadioButton("PromptPay");
            JRadioButton cardButton = new JRadioButton("Credit/Debit card");
            promptPayButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            cardButton.setAlignmentX(Component.CENTER_ALIGNMENT);

            //Adding the payment method radio buttons
            infoPanel.add(promptPayButton);
            infoPanel.add(cardButton);
            infoPanel.add(Box.createVerticalGlue());
            
            //Making only one payment option radio button selectable at a time, this one is for when the user selects promptpay
            promptPayButton.addItemListener(new ItemListener() {
                @Override
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        cardButton.setSelected(false);
                    }
                }
            });
            
            //Making only one payment option radio button selectable at a time, this one is for when the user selects credit/debit card
            cardButton.addItemListener(new ItemListener() {
                @Override
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        promptPayButton.setSelected(false);
                    }
                }
            });
            
            f.add(infoPanel, BorderLayout.CENTER);
            
            //Creating and adding buttons for continuing to payment or back to seat selection
            JButton back = new JButton("Back");
        	JButton next = new JButton("Next");
        	JPanel bnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        	bnPanel.add(back);
            bnPanel.add(next);
            
            f.add(bnPanel, BorderLayout.SOUTH);

            //Disposes the current payment method frame which takes user back to seat selection frame
            back.addActionListener(new ActionListener(){
            	public void actionPerformed(ActionEvent e) {
            		f.dispose();
            	}
            	
            });
            
            //Takes user to payment via promptpay when promptpay radio button is selected and user clicks next
            next.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if(promptPayButton.isSelected()) {
                        new promptPay();
                    }
                }
            });

          //Takes user to payment via credit/debut card when credit/debit card radio button is selected and user clicks next
            next.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if(cardButton.isSelected()) {
                        new creditdebit();
                    }
                }
            });
        }
    	
    }
    
    private class promptPay extends JFrame {
    	
    	//Set start and end times for which the user has to complete the transaction, which is 15 minutes
	    LocalDateTime startTime = LocalDateTime.now();
	    LocalDateTime endTime = startTime.plus(Duration.ofMinutes(15));
	    JLabel countdownLabel = new JLabel(getTimeRemaining());//Also a count down label that updates in real-time to remind the user of how much time they have left
	    
        public promptPay() {

        	//Setting up the frame
            setTitle("PromptPay");
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setSize(520, 760);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout());
            setVisible(true);

            //Arrange count down labels and promptpay payment method label at the top
            JPanel topPanel = new JPanel(new BorderLayout());
            topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.PAGE_AXIS));
            JLabel promptPayLabel = new JLabel("PromptPay");
            promptPayLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            countdownLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            topPanel.add(promptPayLabel, BorderLayout.NORTH);
            topPanel.add(countdownLabel, BorderLayout.CENTER);
            add(topPanel, BorderLayout.NORTH);

            //Adding and arranging the QR code used for payment via promptpay
            JPanel imagePanel = new JPanel();
            imagePanel.setLayout(new BorderLayout());
            ImageIcon promptpayIcon = new ImageIcon(getClass().getResource("/resources/promptpay.jpg"));
            JLabel promptpayImage = new JLabel(promptpayIcon);
            promptpayImage.setHorizontalAlignment(JLabel.CENTER);
            imagePanel.add(promptpayImage, BorderLayout.CENTER);
            add(imagePanel, BorderLayout.CENTER);
            
            //Creating and adding back and paid buttons for if the user wants to go back to select a different payment method or if the user has already paid
            JPanel bottomPanel = new JPanel();
            JButton back = new JButton("Back");
            JButton paid = new JButton("Paid");
            bottomPanel.add(back);
            bottomPanel.add(paid);
            add(bottomPanel, BorderLayout.SOUTH);
            
            //Creating a timer to keep track of how much time the user has left to complete the transaction and updating the count down label accordingly
	        Timer timer = new Timer();
	        timer.scheduleAtFixedRate(new TimerTask() {
	            @Override
	            public void run() {
	                SwingUtilities.invokeLater(() -> countdownLabel.setText(getTimeRemaining()));
	            }
	        }, 0, 1000);
            
	        //Takes the user back to the payment method select screen if the user wishes to change the method of payment
            back.addActionListener(new ActionListener(){
            	public void actionPerformed(ActionEvent e) {
            		dispose();
            	}
            	
            });
            
            //Takes the user to the receipt screen once user has paid
            paid.addActionListener(new ActionListener(){
            	public void actionPerformed(ActionEvent e) {
            		new receipt();
            	}
            	
            });
               
        }
        
	        //Used to update the getTimeRemaining() method with the remaining time the user has to complete the transaction in minutes and seconds and turns it into a formattedTime string
	    	private String getTimeRemaining() {
	    		Duration timeRemaining = Duration.between(LocalDateTime.now(), endTime);
	    		String formattedTime = String.format("%02d:%02d", timeRemaining.toMinutesPart(), timeRemaining.toSecondsPart());
	    	        return "You have " + formattedTime + " minutes to complete this transaction.";
	    	    }	 
    }
    
 public class creditdebit extends JFrame{
	 
	//Set start and end times for which the user has to complete the transaction, which is 15 minutes
	    LocalDateTime startTime = LocalDateTime.now();
	    LocalDateTime endTime = startTime.plus(Duration.ofMinutes(15));
	    JLabel countdownLabel = new JLabel(getTimeRemaining());//Also a count down label that updates in real-time to remind the user of how much time they have left
    	
	 public creditdebit() {
		 
		 	//Setting up the frame
		 	setTitle("Credit/Debit card");
	        setSize(500, 300);
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setLocationRelativeTo(null);
	        setVisible(true);

	        //Create GridLayout to fit all details of paying via credit/debit card
	        JPanel paymentDetailsPanel = new JPanel(new GridLayout(4, 2));
	        paymentDetailsPanel.setBorder(BorderFactory.createTitledBorder("Payment details")); //Creates border around the payment details panel to make it easier to read

	        //Creating textfields for the card details to be filled in
	        JTextField cardNumberField = new JTextField();     
	        JTextField nameOnCardField = new JTextField();
	        JTextField cvvField = new JTextField();
	        JPanel expiryDatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
	        JTextField expiryMonthField = new JTextField(2);//Set preferred columns size to be smaller for month
	        JTextField expiryYearField = new JTextField(4);//Set preferred columns size to be larger for year
	        
	        //Create expiry date panel specifically for expiry date to achieve a nice look
	        expiryDatePanel.add(new JLabel("Expiry date: "));
	        expiryDatePanel.add(expiryMonthField);
	        expiryDatePanel.add(new JLabel("/"));
	        expiryDatePanel.add(expiryYearField);

	        //Adding all the textfields into the payment details panel
	        paymentDetailsPanel.add(new JLabel("Card number: "));
	        paymentDetailsPanel.add(cardNumberField);
	        paymentDetailsPanel.add(new JLabel("Name on card: "));
	        paymentDetailsPanel.add(nameOnCardField);
	        paymentDetailsPanel.add(expiryDatePanel);
	        paymentDetailsPanel.add(new JPanel()); //Empty panel added for formatting
	        paymentDetailsPanel.add(new JLabel("CVV: "));
	        paymentDetailsPanel.add(cvvField);

	        //Creating and adding back and pay buttons for if the user wants to go back to select a different payment method or if the user wants to confirm payment
	        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
	        JButton back = new JButton("Back");
	        JButton pay = new JButton("Pay");
	        buttonPanel.add(back);
	        buttonPanel.add(pay);

	        //Adding all the components in order, including the payment details panel and the count down label
	        setLayout(new BorderLayout());
	        add(paymentDetailsPanel, BorderLayout.CENTER);
	        add(buttonPanel, BorderLayout.SOUTH);
	        countdownLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
	        add(countdownLabel, BorderLayout.NORTH);

	        //Creating a timer to keep track of how much time the user has left to complete the transaction and updating the count down label accordingly
	        Timer timer = new Timer();
	        timer.scheduleAtFixedRate(new TimerTask() {
	            @Override
	            public void run() {
	                SwingUtilities.invokeLater(() -> countdownLabel.setText(getTimeRemaining()));
	            }
	        }, 0, 1000);
	        
	        //Takes the user back to the payment method select screen if the user wishes to change the method of payment
	        back.addActionListener(new ActionListener(){
            	public void actionPerformed(ActionEvent e) {
            		dispose();
            	}
            	
            });
	        
	        //Confirms user's payment details and pays, then takes the user to the receipt screen
	        pay.addActionListener(new ActionListener(){
            	public void actionPerformed(ActionEvent e) {
            		new receipt();
            	}
            	
            });
	 	}
	 
			//Used to update the getTimeRemaining() method with the remaining time the user has to complete the transaction in minutes and seconds and turns it into a formattedTime string
			private String getTimeRemaining() {
				Duration timeRemaining = Duration.between(LocalDateTime.now(), endTime);
				String formattedTime = String.format("%02d:%02d", timeRemaining.toMinutesPart(), timeRemaining.toSecondsPart());
			        return "You have " + formattedTime + " minutes to complete this transaction.";
			    }
		 
	}
 
 	public class receipt extends JFrame{
 		
 		public receipt() {

 			//Creating labels and panel for thanking the user wishing them an enjoyable time in the movies
 			JLabel thankyouLabel = new JLabel("Thank you!");
 			thankyouLabel.setHorizontalAlignment(JLabel.CENTER);
 			JLabel enjoyLabel = new JLabel("Enjoy your movie!");
 			enjoyLabel.setHorizontalAlignment(JLabel.CENTER);
 			JPanel thanksenjoyPanel =  new JPanel(new BorderLayout());
 			thanksenjoyPanel.add(thankyouLabel, BorderLayout.NORTH);
 			thanksenjoyPanel.add(enjoyLabel, BorderLayout.CENTER);

 			//Creating the poster of the movie that the user has selected as well as confirming again what that movie with its name at the bottom
 			JPanel posterPanel = new JPanel(new BorderLayout());
 			posterPanel.add(new JLabel(currentImage), BorderLayout.CENTER);
 			JLabel movieNameLabel = new JLabel("Movie: " + movieName);
 			movieNameLabel.setHorizontalAlignment(JLabel.CENTER);
 			
 			//Adding everything to the panel
 			JPanel p = new JPanel(new BorderLayout());
 			p.add(thanksenjoyPanel, BorderLayout.NORTH);
 			p.add(posterPanel, BorderLayout.CENTER);
 			p.add(movieNameLabel, BorderLayout.SOUTH);
 			
 			//Setting up the frame
 			setTitle("Receipt");
 			setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
 			setSize(1010, 1180);
 			add(p);
 			pack();
 			setLocationRelativeTo(null);
 			setVisible(true);
 			
 		}
 	}
         
}
