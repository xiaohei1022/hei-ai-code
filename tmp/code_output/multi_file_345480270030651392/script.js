// 平滑滚动
document.querySelectorAll('.nav-links a').forEach(link => {
    link.addEventListener('click', (e) => {
        e.preventDefault();
        document.querySelector(link.getAttribute('href')).scrollIntoView({ 
            behavior: 'smooth' 
        });
    });
});

// 导航栏滚动效果
window.addEventListener('scroll', () => {
    const nav = document.querySelector('.nav');
    nav.style.background = window.scrollY > 50 ? 'rgba(255,255,255,0.95)' : '#fff';
});

// 卡片点击效果
document.querySelectorAll('.card').forEach(card => {
    card.addEventListener('click', () => {
        alert('查看文章详情');
    });
});