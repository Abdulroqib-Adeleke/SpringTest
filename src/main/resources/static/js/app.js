// Highlight active nav link
document.addEventListener('DOMContentLoaded', () => {
    const links = document.querySelectorAll('.nav-links a');
    const path = window.location.pathname;

    links.forEach(link => {
        const href = link.getAttribute('href');
        if (href === path || (href !== '/' && path.startsWith(href))) {
            link.style.background = 'var(--secondary)';
            link.style.color = 'var(--primary)';
        }
    });
});
