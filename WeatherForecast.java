import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class WeatherForecast extends JFrame {
    private JPanel sidePanel, mainPanel, cityCardsPanel, weatherDetailsPanel;
    private String[] cities = {"Bengaluru", "Chennai", "Mumbai", "Kolkata", "Delhi", "Leh"};
    private String[] temperatures = {"25°C", "38°C", "35°C", "27°C", "28°C", "5°C"};
    private String[] weatherConditions = {"Cloudy", "Sunny", "Rainy", "Partly Cloudy", "Clear", "Snow"};
    private String[] humidity = {"65%", "70%", "75%", "80%", "45%", "30%"};
    private String[] windSpeed = {"12 km/h", "15 km/h", "20 km/h", "18 km/h", "25 km/h", "10 km/h"};
    private String[] pressure = {"1015 hPa", "1012 hPa", "1010 hPa", "1013 hPa", "1014 hPa", "1018 hPa"};
    private String[] visibility = {"10 km", "8 km", "6 km", "7 km", "9 km", "12 km"};
    private String[] feelsLike = {"27°C", "32°C", "30°C", "29°C", "24°C", "2°C"};
    private String[] precipitation = {"30%", "10%", "80%", "40%", "5%", "60%"};
    
    public WeatherForecast() {
        setTitle("METEOROLOG");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Initialize main components
        createSidePanel();
        createMainPanel();
        
        // Add panels to frame
        add(sidePanel, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
        
        // Set theme colors
        getContentPane().setBackground(new Color(245, 245, 255));
    }
    
    private void createSidePanel() {
        sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(200, getHeight()));
        sidePanel.setBackground(new Color(82, 86, 255));
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        
        // Add logo
        JLabel logoLabel = new JLabel("WEAFORCAST");
        logoLabel.setForeground(new Color(255, 253, 208));
        logoLabel.setFont(new Font("Montserrat", Font.BOLD, 24));
        logoLabel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Add menu items
        String[] menuItems = {"Dashboard", "Settings"};
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(82, 86, 255));
        
        for (String item : menuItems) {
            JButton menuButton = new JButton(item);
            styleMenuButton(menuButton);
            menuPanel.add(menuButton);
            menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        
        sidePanel.add(logoLabel);
        sidePanel.add(menuPanel);
        
        // Add current weather card
        createCurrentWeatherCard();
    }
    
    private void createMainPanel() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        

        
        // Create city cards panel
        createCityCardsPanel();
        
        // Create weather details panel
        createWeatherDetailsPanel();
        
        
        mainPanel.add(Box.createRigidArea(new Dimension(0, 7)));
        mainPanel.add(cityCardsPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 7)));
        mainPanel.add(weatherDetailsPanel);
    }
    
    private void createCityCardsPanel() {
        cityCardsPanel = new JPanel();
        cityCardsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 20));
        cityCardsPanel.setBackground(Color.WHITE);
        
        for (int i = 0; i < cities.length; i++) {
            JPanel cityCard = createCityCard(cities[i], temperatures[i]);
            cityCardsPanel.add(cityCard);
        }
    }
    
    private JPanel createCityCard(String cityName, String temperature) {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(180, 220));
        card.setBackground(new Color(248, 249, 250));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        
        // Update image loading with multiple format support
        try {
            String[] formats = {".jpg", ".jpeg", ".png", ".gif"};
            boolean imageLoaded = false;
            
            for (String format : formats) {
                String imagePath = "/images/" + cityName.toLowerCase() + format;
                ImageIcon cityIcon = new ImageIcon(getClass().getResource(imagePath));
                
                if (cityIcon.getImageLoadStatus() == MediaTracker.COMPLETE) {
                    Image scaledImage = cityIcon.getImage().getScaledInstance(160, 120, Image.SCALE_SMOOTH);
                    JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
                    card.add(imageLabel);
                    imageLoaded = true;
                    break;
                }
            }
            
            if (!imageLoaded) {
                addPlaceholder(card, cityName);
            }
        } catch (Exception e) {
            addPlaceholder(card, cityName);
        }
        
        // Add weather icon based on condition
        String condition = weatherConditions[Arrays.asList(cities).indexOf(cityName)];
        JLabel weatherIcon = createWeatherIcon(condition);
        
        // Style labels
        JLabel cityLabel = new JLabel(cityName);
        cityLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        cityLabel.setForeground(new Color(33, 37, 41));
        
        JLabel tempLabel = new JLabel(temperature);
        tempLabel.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        tempLabel.setForeground(new Color(40, 167, 69));
        
        JLabel conditionLabel = new JLabel(condition);
        conditionLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        conditionLabel.setForeground(new Color(108, 117, 125));
        
        // Add components with proper spacing
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(cityLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(weatherIcon);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(tempLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(conditionLabel);
        
        // Add hover effect
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(232, 245, 253));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(new Color(248, 249, 250));
            }
        });
        
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int index = Arrays.asList(cities).indexOf(cityName);
                updateWeatherDetails(cityName, index);
            }
        });
        
        return card;
    }
    
    private void addPlaceholder(JPanel card, String cityName) {
        JPanel placeholder = new JPanel();
        placeholder.setPreferredSize(new Dimension(160, 120));
        placeholder.setBackground(new Color(200, 200, 200));
        JLabel placeholderText = new JLabel(cityName);
        placeholderText.setForeground(Color.DARK_GRAY);
        placeholder.add(placeholderText);
        card.add(placeholder);
    }
    
    private JLabel createWeatherIcon(String condition) {
        String[] formats = {".png", ".jpg", ".gif"};
        String baseIconPath = "/icons/" + condition.toLowerCase();
        
        for (String format : formats) {
            try {
                ImageIcon icon = new ImageIcon(getClass().getResource(baseIconPath + format));
                if (icon.getImageLoadStatus() == MediaTracker.COMPLETE) {
                    Image scaledIcon = icon.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
                    return new JLabel(new ImageIcon(scaledIcon));
                }
            } catch (Exception e) {
                // Continue to next format
                continue;
            }
        }
        
        // Return fallback symbol if no image format works
        return new JLabel("\u2600"); // ☀ as fallback
    }
    
    private void createWeatherDetailsPanel() {
        weatherDetailsPanel = new JPanel();
        weatherDetailsPanel.setLayout(new BorderLayout());
        weatherDetailsPanel.setBackground(Color.WHITE);
        weatherDetailsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Weather Details"),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Add initial message
        JLabel initialMessage = new JLabel("Click on a city card to view detailed weather information");
        initialMessage.setHorizontalAlignment(JLabel.CENTER);
        weatherDetailsPanel.add(initialMessage, BorderLayout.CENTER);
    }
    
    private void createCurrentWeatherCard() {
        JPanel weatherCard = new JPanel();
        weatherCard.setBackground(new Color(82, 86, 255));
        weatherCard.setBorder(new EmptyBorder(20, 20, 20, 20));
        weatherCard.setLayout(new BoxLayout(weatherCard, BoxLayout.Y_AXIS));
        
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        
        JLabel timeLabel = new JLabel(now.format(formatter));
        JLabel tempLabel = new JLabel("25°C");
        JLabel cityLabel = new JLabel("Bengaluru");
        
        timeLabel.setForeground(Color.WHITE);
        tempLabel.setForeground(Color.WHITE);
        cityLabel.setForeground(Color.WHITE);
        
        weatherCard.add(timeLabel);
        weatherCard.add(Box.createRigidArea(new Dimension(0, 10)));
        weatherCard.add(tempLabel);
        weatherCard.add(Box.createRigidArea(new Dimension(0, 5)));
        weatherCard.add(cityLabel);
        
        sidePanel.add(weatherCard);
    }
    
    private void styleMenuButton(JButton button) {
        button.setBackground(new Color(82, 86, 255));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(63, 66, 235));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(82, 86, 255));
            }
        });
    }
    
    private void updateWeatherDetails(String cityName, int index) {
        weatherDetailsPanel.removeAll();
        
        JPanel detailsGrid = new JPanel(new GridLayout(3, 2, 20, 20));
        detailsGrid.setBackground(Color.WHITE);
        
        // Create detail panels with text symbols instead of emojis
        addDetailPanel(detailsGrid, "Humidity", humidity[index], "\u25CB");  // ○
        addDetailPanel(detailsGrid, "Wind Speed", windSpeed[index], "\u2192"); // →
        addDetailPanel(detailsGrid, "Pressure", pressure[index], "\u25B2"); // ▲
        addDetailPanel(detailsGrid, "Visibility", visibility[index], "\u25A1"); // □
        addDetailPanel(detailsGrid, "Feels Like", feelsLike[index], "\u25CF"); // ●
        addDetailPanel(detailsGrid, "Precipitation", precipitation[index], "\u25BC"); // ▼
        
        // Add city name and temperature as header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        JLabel cityLabel = new JLabel(cityName);
        cityLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerPanel.add(cityLabel);
        
        weatherDetailsPanel.add(headerPanel, BorderLayout.NORTH);
        weatherDetailsPanel.add(detailsGrid, BorderLayout.CENTER);
        
        weatherDetailsPanel.revalidate();
        weatherDetailsPanel.repaint();
    }
    
    private void addDetailPanel(JPanel parent, String title, String value, String symbol) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(248, 249, 250));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel symbolLabel = new JLabel(symbol);
        symbolLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        JLabel titleLabel = new JLabel(title);
        JLabel valueLabel = new JLabel(value);
        
        symbolLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        valueLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        
        panel.add(symbolLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(valueLabel);
        
        parent.add(panel);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WeatherForecast app = new WeatherForecast();
            app.setVisible(true);
        });
    }
}