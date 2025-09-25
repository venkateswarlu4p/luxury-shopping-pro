# 🛍️ Luxury Shopping Pro - Elegant E-commerce Platform

A sophisticated Spring Boot e-commerce application featuring luxury fashion and jewelry with elegant design, smooth animations, and comprehensive shopping functionality.

## ✨ Features

### 🎨 Design & User Experience
- **Parallax Hero Section** - Smooth scrolling effects with elegant background imagery
- **Gold Accent Theme** - Prominent gold accents throughout the site for luxury feel
- **Smooth Animations** - CSS3 transitions and JavaScript animations for fluid interactions
- **Mobile-First Design** - Responsive layout with slide-out mobile menu
- **Elegant Product Grid** - Hover zoom effects and sophisticated product cards
- **Luxury Brand Story** - Interactive timeline showcasing brand history

### 🛒 E-commerce Features
- **Product Catalog** - Comprehensive product management with categories and filters
- **Shopping Cart** - Elegant cart with quantity controls and real-time updates
- **User Authentication** - Secure login system with role-based access
- **Product Search** - Advanced search with filters by category, price, color, size
- **Wishlist** - Save favorite items for later
- **Product Reviews** - Customer rating and review system
- **Order Management** - Complete order processing workflow

### 🚀 Technical Features
- **Spring Boot 3.2** - Modern Java framework with latest features
- **Spring Security** - Secure authentication and authorization
- **Spring Data JPA** - Efficient database operations
- **H2 Database** - In-memory database for development
- **Thymeleaf** - Server-side templating engine
- **RESTful APIs** - Clean API design for frontend integration
- **Responsive Design** - Mobile-optimized interface

## 🏗️ Project Structure

```
ShoppingCartProj/
├── src/
│   ├── main/
│   │   ├── java/com/luxuryshopping/
│   │   │   ├── entity/          # JPA entities
│   │   │   ├── repository/      # Data access layer
│   │   │   ├── service/         # Business logic
│   │   │   ├── controller/      # Web controllers
│   │   │   ├── config/          # Configuration classes
│   │   │   └── ShoppingCartProApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/         # Stylesheets
│   │       │   └── js/          # JavaScript files
│   │       ├── templates/       # Thymeleaf templates
│   │       └── application.yml  # Application configuration
│   └── test/                    # Test files
├── pom.xml                     # Maven dependencies
└── README.md                   # This file
```

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd ShoppingCartProj
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open your browser and go to `http://localhost:8080`
   - Admin login: `admin@luxurypro.com` / `admin123`
   - Customer login: `jane@example.com` / `password123`

### Database Access
- H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

## 🎯 Key Features in Detail

### 1. Parallax Hero Section
- Smooth scrolling background effects
- Elegant typography with gold accents
- Call-to-action buttons with hover animations
- Responsive design for all screen sizes

### 2. Product Catalog
- **Categories**: Dresses, Jewelry, Accessories, Shoes, Bags
- **Advanced Filtering**: By category, price range, color, size, brand
- **Search Functionality**: Real-time search with suggestions
- **Product Cards**: Hover effects, zoom animations, quick actions
- **Pagination**: Efficient loading of large product catalogs

### 3. Shopping Cart
- **Real-time Updates**: Instant quantity and price updates
- **Quantity Controls**: Easy increment/decrement with validation
- **Item Management**: Add, remove, and update cart items
- **Price Calculation**: Automatic subtotal, tax, and total calculation
- **Persistent Cart**: Cart state maintained across sessions

### 4. Mobile Optimization
- **Slide-out Menu**: Smooth mobile navigation
- **Touch-friendly Interface**: Optimized for mobile interactions
- **Responsive Grid**: Adaptive product grid layout
- **Mobile Cart**: Streamlined mobile cart experience

### 5. Luxury Brand Story
- **Interactive Timeline**: Animated brand history
- **Visual Storytelling**: Engaging brand narrative
- **Milestone Markers**: Key achievements and milestones
- **Responsive Design**: Timeline adapts to all screen sizes

## 🎨 Design System

### Color Palette
- **Primary Gold**: #D4AF37
- **Secondary Gold**: #F4E4BC
- **Accent Gold**: #FFD700
- **Dark Gold**: #B8860B
- **Black**: #1a1a1a
- **White**: #ffffff
- **Cream**: #faf9f7

### Typography
- **Primary Font**: Playfair Display (Headings)
- **Secondary Font**: Inter (Body text)
- **Font Weights**: 300, 400, 500, 600, 700

### Animations
- **Smooth Transitions**: 0.3s cubic-bezier easing
- **Hover Effects**: Scale, color, and shadow transitions
- **Loading States**: Spinner animations and skeleton screens
- **Scroll Animations**: Fade-in and slide-up effects

## 🔧 Configuration

### Application Properties
```yaml
spring:
  application:
    name: shopping-cart-pro
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
    username: sa
    password: password
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
  security:
    user:
      name: admin
      password: admin123
      roles: ADMIN
```

### Database Configuration
The application uses H2 in-memory database for development. To use MySQL or PostgreSQL:

1. Add the respective driver dependency to `pom.xml`
2. Update `application.yml` with your database configuration
3. Create the database schema

## 🧪 Testing

### Run Tests
```bash
mvn test
```

### Test Coverage
- Unit tests for services and repositories
- Integration tests for controllers
- Security tests for authentication
- Frontend tests for user interactions

## 📱 Mobile Features

### Responsive Breakpoints
- **Mobile**: < 768px
- **Tablet**: 768px - 1024px
- **Desktop**: > 1024px

### Mobile-Specific Features
- Touch-optimized buttons and controls
- Swipe gestures for product navigation
- Mobile-friendly forms and inputs
- Optimized images and loading

## 🚀 Deployment

### Production Deployment
1. **Build for production**
   ```bash
   mvn clean package -Pproduction
   ```

2. **Configure production database**
   - Update `application-prod.yml`
   - Set up MySQL/PostgreSQL database
   - Configure security settings

3. **Deploy to cloud platform**
   - Heroku, AWS, Google Cloud, or Azure
   - Configure environment variables
   - Set up SSL certificates

### Docker Deployment
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/shopping-cart-pro-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 🔒 Security Features

- **Spring Security** integration
- **CSRF protection** for forms
- **Password encryption** with BCrypt
- **Role-based access control**
- **Secure session management**
- **Input validation** and sanitization

## 📊 Performance Optimizations

- **Lazy loading** for product images
- **Pagination** for large datasets
- **Caching** for frequently accessed data
- **Compressed assets** for faster loading
- **CDN integration** for static resources
- **Database indexing** for query optimization

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Unsplash** for beautiful product images
- **Font Awesome** for icons
- **Google Fonts** for typography
- **Spring Boot** community for excellent documentation
- **Thymeleaf** for templating engine

## 📞 Support

For support, email support@luxurypro.com or create an issue in the repository.

---

**Built with ❤️ using Spring Boot and modern web technologies**
