/**
 * SmartNexus Web Application - Interactive Features
 * Dark Theme + Meme-Style Modern UI
 */

document.addEventListener('DOMContentLoaded', function() {
    // Initialize all components
    initSidebar();
    initThemeToggle();
    initAnimations();
    initTooltips();
    initCalendar();
});

/**
 * Sidebar Toggle for Mobile
 */
function initSidebar() {
    const sidebar = document.getElementById('sidebar');
    const sidebarToggle = document.getElementById('sidebarToggle');
    const mobileSidebarToggle = document.getElementById('mobileSidebarToggle');
    
    if (sidebarToggle) {
        sidebarToggle.addEventListener('click', () => {
            sidebar.classList.toggle('show');
        });
    }
    
    if (mobileSidebarToggle) {
        mobileSidebarToggle.addEventListener('click', () => {
            sidebar.classList.toggle('show');
        });
    }
    
    // Close sidebar when clicking outside on mobile
    document.addEventListener('click', (e) => {
        if (window.innerWidth < 992) {
            if (!sidebar.contains(e.target) && !mobileSidebarToggle?.contains(e.target)) {
                sidebar.classList.remove('show');
            }
        }
    });
}

/**
 * Theme Toggle (Dark/Light)
 */
function initThemeToggle() {
    const themeToggle = document.getElementById('themeToggle');
    const body = document.body;
    
    // Check for saved theme preference
    const savedTheme = localStorage.getItem('smartnexus-theme');
    if (savedTheme) {
        body.classList.toggle('light-theme', savedTheme === 'light');
    }
    
    if (themeToggle) {
        themeToggle.addEventListener('click', () => {
            body.classList.toggle('light-theme');
            const isLight = body.classList.contains('light-theme');
            localStorage.setItem('smartnexus-theme', isLight ? 'light' : 'dark');
            
            // Update icon
            const icon = themeToggle.querySelector('i');
            icon.className = isLight ? 'bi bi-sun' : 'bi bi-moon-stars';
        });
    }
}

/**
 * Initialize Animations on Scroll
 */
function initAnimations() {
    const animatedElements = document.querySelectorAll('.stat-card, .channel-card, .meeting-card, .action-card');
    
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.style.opacity = '1';
                entry.target.style.transform = 'translateY(0)';
            }
        });
    }, { threshold: 0.1 });
    
    animatedElements.forEach(el => {
        el.style.opacity = '0';
        el.style.transform = 'translateY(20px)';
        el.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
        observer.observe(el);
    });
}

/**
 * Initialize Bootstrap Tooltips
 */
function initTooltips() {
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });
}

/**
 * Calendar Navigation Functions
 */
let currentDate = new Date();

function initCalendar() {
    // Calendar is initialized in the HTML
}

function previousMonth() {
    currentDate.setMonth(currentDate.getMonth() - 1);
    updateCalendarDisplay();
}

function nextMonth() {
    currentDate.setMonth(currentDate.getMonth() + 1);
    updateCalendarDisplay();
}

function goToToday() {
    currentDate = new Date();
    updateCalendarDisplay();
}

function updateCalendarDisplay() {
    const monthElement = document.querySelector('.calendar-month');
    if (monthElement) {
        const options = { year: 'numeric', month: 'long' };
        monthElement.textContent = currentDate.toLocaleDateString('fr-FR', options);
    }
    
    // TODO: Fetch new calendar data via AJAX
    console.log('Calendar updated to:', currentDate);
}

/**
 * Meeting Functions
 */
function joinMeeting(meetingId) {
    // TODO: Connect to Google Meet or internal video system
    console.log('Joining meeting:', meetingId);
    alert('Connexion au meeting... 🎥');
}

function createMeeting() {
    const form = document.getElementById('meetingForm');
    if (!form) return;
    
    const formData = new FormData(form);
    const meetingData = Object.fromEntries(formData);
    
    // Validate
    if (!meetingData.titre) {
        alert('Veuillez entrer un titre pour le meeting! 📝');
        return;
    }
    
    // TODO: Submit to backend
    console.log('Creating meeting:', meetingData);
    
    // Show success notification
    showNotification('Meeting créé avec succès! 🎉', 'success');
    
    // Close modal
    const modal = bootstrap.Modal.getInstance(document.getElementById('newMeetingModal'));
    if (modal) modal.hide();
    
    // Reload page after short delay
    setTimeout(() => location.reload(), 1000);
}

/**
 * Channel Functions
 */
function createChannel() {
    const form = document.getElementById('channelForm');
    if (!form) return;
    
    const formData = new FormData(form);
    const channelData = Object.fromEntries(formData);
    
    if (!channelData.nom) {
        alert('Veuillez entrer un nom pour le canal! 📢');
        return;
    }
    
    console.log('Creating channel:', channelData);
    showNotification('Canal créé avec succès! 📢', 'success');
    
    const modal = bootstrap.Modal.getInstance(document.getElementById('newChannelModal'));
    if (modal) modal.hide();
    
    setTimeout(() => location.reload(), 1000);
}

/**
 * Poll Functions
 */
function createPoll() {
    const form = document.getElementById('pollForm');
    if (!form) return;
    
    const formData = new FormData(form);
    const pollData = Object.fromEntries(formData);
    
    if (!pollData.question) {
        alert('Veuillez entrer une question pour le sondage! 📊');
        return;
    }
    
    console.log('Creating poll:', pollData);
    showNotification('Sondage créé avec succès! 📊', 'success');
    
    const modal = bootstrap.Modal.getInstance(document.getElementById('newPollModal'));
    if (modal) modal.hide();
    
    setTimeout(() => location.reload(), 1000);
}

let pollOptionCount = 2;

function addPollOption() {
    pollOptionCount++;
    const container = document.getElementById('pollOptions');
    if (!container) return;
    
    const div = document.createElement('div');
    div.className = 'input-group mb-2';
    div.innerHTML = `
        <span class="input-group-text" style="background: var(--bg-tertiary); border: 1px solid var(--bg-tertiary); color: var(--text-primary);">${pollOptionCount}</span>
        <input type="text" class="form-control" style="background: var(--bg-tertiary); border: 1px solid var(--bg-tertiary); color: var(--text-primary);" placeholder="Option ${pollOptionCount}">
        <button type="button" class="btn btn-outline-danger" onclick="this.parentElement.remove()">
            <i class="bi bi-trash"></i>
        </button>
    `;
    container.appendChild(div);
}

/**
 * Notification System
 */
function showNotification(message, type = 'info') {
    // Create notification element
    const notification = document.createElement('div');
    notification.className = `alert alert-${type} notification-toast`;
    notification.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        z-index: 9999;
        padding: 16px 24px;
        border-radius: 12px;
        background: ${type === 'success' ? 'var(--accent-green)' : 'var(--accent-blue)'};
        color: white;
        font-weight: 600;
        box-shadow: 0 4px 20px rgba(0,0,0,0.3);
        animation: slideIn 0.3s ease;
    `;
    notification.innerHTML = `
        <i class="bi bi-check-circle-fill me-2"></i>
        ${message}
    `;
    
    document.body.appendChild(notification);
    
    // Remove after 3 seconds
    setTimeout(() => {
        notification.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

/**
 * Search Functionality
 */
document.addEventListener('input', function(e) {
    if (e.target.closest('.search-box input')) {
        const searchTerm = e.target.value.toLowerCase();
        const cards = document.querySelectorAll('.channel-card, .meeting-card');
        
        cards.forEach(card => {
            const title = card.querySelector('.channel-card-title, .meeting-title')?.textContent.toLowerCase();
            if (title && title.includes(searchTerm)) {
                card.style.display = '';
            } else {
                card.style.display = 'none';
            }
        });
    }
});

/**
 * Filter Buttons
 */
document.addEventListener('click', function(e) {
    if (e.target.classList.contains('filter-btn') || e.target.closest('.filter-btn')) {
        const btn = e.target.closest('.filter-btn') || e.target;
        document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
        btn.classList.add('active');
    }
});

/**
 * View Tabs (Calendar)
 */
document.addEventListener('click', function(e) {
    if (e.target.classList.contains('view-tab')) {
        document.querySelectorAll('.view-tab').forEach(tab => tab.classList.remove('active'));
        e.target.classList.add('active');
    }
});

/**
 * Easter Egg - Konami Code
 */
let konamiCode = [];
const konamiSequence = ['ArrowUp', 'ArrowUp', 'ArrowDown', 'ArrowDown', 'ArrowLeft', 'ArrowRight', 'ArrowLeft', 'ArrowRight', 'b', 'a'];

document.addEventListener('keydown', (e) => {
    konamiCode.push(e.key);
    konamiCode = konamiCode.slice(-10);
    
    if (konamiCode.join(',') === konamiSequence.join(',')) {
        document.body.style.animation = 'rainbow-bg 2s linear infinite';
        showNotification('🎮 Meme Mode Activated! 🚀', 'success');
        
        // Add floating emojis
        for (let i = 0; i < 20; i++) {
            createFloatingEmoji();
        }
    }
});

function createFloatingEmoji() {
    const emojis = ['🚀', '💎', '🔥', '✨', '🎯', '🎨', '💻', '🎸'];
    const emoji = document.createElement('div');
    emoji.textContent = emojis[Math.floor(Math.random() * emojis.length)];
    emoji.style.cssText = `
        position: fixed;
        font-size: 24px;
        pointer-events: none;
        z-index: 9999;
        left: ${Math.random() * 100}vw;
        top: 100vh;
        animation: float-up 3s ease-out forwards;
    `;
    document.body.appendChild(emoji);
    setTimeout(() => emoji.remove(), 3000);
}

// Add keyframe for floating emojis
const style = document.createElement('style');
style.textContent = `
    @keyframes float-up {
        to {
            transform: translateY(-100vh) rotate(360deg);
            opacity: 0;
        }
    }
    @keyframes rainbow-bg {
        0% { filter: hue-rotate(0deg); }
        100% { filter: hue-rotate(360deg); }
    }
    @keyframes slideIn {
        from { transform: translateX(100%); opacity: 0; }
        to { transform: translateX(0); opacity: 1; }
    }
    @keyframes slideOut {
        from { transform: translateX(0); opacity: 1; }
        to { transform: translateX(100%); opacity: 0; }
    }
`;
document.head.appendChild(style);
