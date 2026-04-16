# 🚀 SmartNexus Web Frontend

Modern Java Web Frontend with **Spring Boot + Thymeleaf** + **Meme-Style Dark UI**

![Version](https://img.shields.io/badge/version-1.0.0-blue.svg)
![Java](https://img.shields.io/badge/Java-17-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green.svg)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-green.svg)

## 📸 Screenshots Reference

This frontend recreates exactly the UI from these screenshots:
1. **Dashboard** - Collaboration Matrix with stats, charts, channel velocity
2. **Calendar** - Meeting scheduler with monthly/weekly/day views
3. **Channels** - Communication channels grid (message + vocal)
4. **Meetings** - Meeting cards with status and actions
5. **Polls** - Sondages (surveys) management

## 🎨 UI Features - "Meme-Style Modern"

### Dark Theme
- Deep navy background (`#0f172a`)
- Glassmorphism cards with subtle borders
- Gradient text effects
- Glowing accents

### Meme-Style Improvements
- 🔥 **Animated elements**: Pulsing badges, bouncing notifications
- 🌈 **Rainbow effects**: Konami code easter egg (↑↑↓↓←→←→BA)
- 💎 **Emojis everywhere**: Fun, engaging UI elements
- ✨ **Hover glow effects**: Interactive feedback
- 🎮 **Gaming-style stats**: Big numbers, progress indicators
- 🚀 **Floating animations**: Smooth transitions

### Color Palette
```css
--bg-primary: #0f172a       /* Deep navy */
--bg-secondary: #1e293b     /* Card background */
--accent-blue: #3b82f6      /* Primary blue */
--accent-cyan: #06b6d4      /* Info cyan */
--accent-purple: #8b5cf6    /* Vocal channels */
--accent-pink: #ec4899      /* Notifications */
--accent-orange: #f97316    /* Warnings/CTA */
--accent-green: #10b981     /* Success */
--accent-yellow: #f59e0b    /* Active tabs */
```

## 📁 Project Structure

```
src/main/
├── java/com/smartnexus/web/
│   ├── SmartNexusWebApplication.java
│   └── controller/
│       ├── DashboardController.java    # /, /dashboard
│       ├── CalendarController.java       # /calendar
│       ├── ChannelController.java        # /channels
│       ├── MeetingController.java        # /meetings
│       └── PollController.java           # /polls
│
├── resources/
│   ├── application-web.properties
│   ├── templates/
│   │   ├── layout/
│   │   │   └── main.html               # Main layout (sidebar + header)
│   │   ├── dashboard.html              # Collaboration Matrix
│   │   ├── calendar.html               # Meeting calendar
│   │   ├── channels.html               # Channel grid
│   │   ├── meetings.html               # Meeting cards
│   │   └── polls.html                  # Sondages
│   │
│   └── static/
│       ├── css/
│       │   └── smartnexus-theme.css    # Dark theme + meme styles
│       └── js/
│           └── smartnexus-app.js       # Interactivity + animations
│
pom-web.xml                              # Spring Boot dependencies
```

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL (optional, for full integration)

### Installation

1. **Backup your existing pom.xml** (if needed):
   ```bash
   mv pom.xml pom-javafx.xml
   cp pom-web.xml pom.xml
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the app**:
   - Open browser: http://localhost:8080
   - Dashboard: http://localhost:8080/dashboard
   - Calendar: http://localhost:8080/calendar
   - Channels: http://localhost:8080/channels
   - Meetings: http://localhost:8080/meetings
   - Polls: http://localhost:8080/polls

## 🎯 Available Routes

| Route | Controller | Template | Description |
|-------|------------|----------|-------------|
| `/` | DashboardController | dashboard.html | Collaboration Matrix |
| `/dashboard` | DashboardController | dashboard.html | Dashboard alias |
| `/calendar` | CalendarController | calendar.html | Meeting scheduler |
| `/channels` | ChannelController | channels.html | Channel grid |
| `/meetings` | MeetingController | meetings.html | Meeting list |
| `/polls` | PollController | polls.html | Sondages |

## 🎨 Customization

### Theme Toggle
Click the 🌙 moon icon in the header to switch between dark/light themes.

### Meme Easter Eggs
- **Konami Code**: Press ↑↑↓↓←→←→BA for rainbow mode 🌈
- **Animated badges**: Pulsing notification counters
- **Hover effects**: Cards glow and lift on hover

## 🔌 Backend Integration

### API Endpoints (to implement)
The frontend expects these REST endpoints:

```java
// Meetings API
GET    /api/meetings              # List all meetings
POST   /api/meetings              # Create meeting
PUT    /api/meetings/{id}         # Update meeting
DELETE /api/meetings/{id}         # Delete meeting

// Channels API
GET    /api/channels              # List channels
POST   /api/channels              # Create channel

// Polls API
GET    /api/polls                 # List polls
POST   /api/polls                 # Create poll
POST   /api/polls/{id}/vote       # Vote on poll
```

### Database Integration
Update `application-web.properties`:
```properties
# Database (optional - add Spring Data JPA for full CRUD)
spring.datasource.url=jdbc:mysql://localhost:3306/smartnexus
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

## 🎭 UI Components

### Cards
- `stat-card` - Dashboard statistics with gradient top border
- `channel-card` - Channel items with type indicator (message/vocal)
- `meeting-card` - Meeting info with status badges
- `poll-card` - Survey items with vote counts

### Buttons
- `btn-meme-primary` - Orange gradient CTA button
- `btn-meme-secondary` - Dark secondary button

### Badges
- `channel-status` - Active/inactive indicator
- `meeting-status` - Planned/In-progress badge
- `nav-badge` - Notification counter with pulse

## 🛠️ Development

### Hot Reload
Spring Boot DevTools is included - changes reload automatically!

### Adding New Pages
1. Create controller method
2. Create Thymeleaf template
3. Add to sidebar navigation in `layout/main.html`
4. Add route to table above

### Custom CSS Variables
Edit `smartnexus-theme.css` :root for global theme changes.

## 📱 Responsive Design

- **Desktop** (>992px): Full sidebar + grid layouts
- **Tablet** (768-992px): Collapsible sidebar
- **Mobile** (<768px): Single column, hamburger menu

## 🔒 Security (Optional)

Add Spring Security for authentication:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
```

## 🎉 Credits

- **Design System**: Based on screenshot analysis
- **Icons**: Bootstrap Icons
- **Fonts**: Inter + Poppins (Google Fonts)
- **CSS Framework**: Bootstrap 5 (customized)

## 📄 License

Part of SmartNexus Project - Esprit PIDEV 3A 2026

---

**Made with 💙 and lots of ☕ by the SmartNexus Team**

🚀 *"Collaboration matrix at 107% efficiency!"* 🔥
