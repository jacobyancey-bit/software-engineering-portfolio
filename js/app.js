/**
 * CS 499 Capstone ePortfolio — Interactive Client Scripts
 * Author: Jacob Allen Yancey | Dangling Dice Studios L.L.C.
 */

document.addEventListener('DOMContentLoaded', () => {
  initThemeToggle();
  initMobileMenu();
  initScrollSpy();
  initVideoPlayerControls();
  initTabSwitchers();
  initCodeCopyButtons();
  initOutcomesFilter();
});

/* --------------------------------------------------------------------------
   1. Theme Toggle (Dark / Light Mode)
   -------------------------------------------------------------------------- */
function initThemeToggle() {
  const themeToggleBtn = document.getElementById('theme-toggle-btn');
  const themeIcon = document.getElementById('theme-icon');
  
  // Check persisted theme or default to dark
  const savedTheme = localStorage.getItem('cs499-theme') || 'dark';
  document.documentElement.setAttribute('data-theme', savedTheme);
  updateThemeIcon(savedTheme);

  if (themeToggleBtn) {
    themeToggleBtn.addEventListener('click', () => {
      const currentTheme = document.documentElement.getAttribute('data-theme') || 'dark';
      const newTheme = currentTheme === 'dark' ? 'light' : 'dark';
      
      document.documentElement.setAttribute('data-theme', newTheme);
      localStorage.setItem('cs499-theme', newTheme);
      updateThemeIcon(newTheme);
    });
  }

  function updateThemeIcon(theme) {
    if (!themeIcon) return;
    if (theme === 'light') {
      themeIcon.textContent = '🌙'; // Click to switch to dark
      themeToggleBtn.setAttribute('title', 'Switch to Dark Mode');
      themeToggleBtn.setAttribute('aria-label', 'Switch to Dark Mode');
    } else {
      themeIcon.textContent = '☀️'; // Click to switch to light
      themeToggleBtn.setAttribute('title', 'Switch to Light Mode');
      themeToggleBtn.setAttribute('aria-label', 'Switch to Light Mode');
    }
  }
}

/* --------------------------------------------------------------------------
   2. Mobile Menu Navigation
   -------------------------------------------------------------------------- */
function initMobileMenu() {
  const menuBtn = document.getElementById('mobile-menu-btn');
  const navMenu = document.getElementById('nav-menu');

  if (menuBtn && navMenu) {
    menuBtn.addEventListener('click', () => {
      const isOpen = navMenu.classList.toggle('open');
      menuBtn.setAttribute('aria-expanded', isOpen);
      menuBtn.textContent = isOpen ? '✕' : '☰';
    });

    // Close menu when clicking any nav link
    navMenu.querySelectorAll('.nav-link').forEach(link => {
      link.addEventListener('click', () => {
        navMenu.classList.remove('open');
        menuBtn.setAttribute('aria-expanded', 'false');
        menuBtn.textContent = '☰';
      });
    });
  }
}

/* --------------------------------------------------------------------------
   3. ScrollSpy: Highlight Active Navigation Section
   -------------------------------------------------------------------------- */
function initScrollSpy() {
  const sections = document.querySelectorAll('section[id]');
  const navLinks = document.querySelectorAll('.nav-link[href^="#"]');

  window.addEventListener('scroll', () => {
    let scrollY = window.pageYOffset;

    sections.forEach(current => {
      const sectionHeight = current.offsetHeight;
      const sectionTop = current.offsetTop - 120;
      const sectionId = current.getAttribute('id');

      if (scrollY > sectionTop && scrollY <= sectionTop + sectionHeight) {
        navLinks.forEach(link => {
          link.classList.remove('active');
          if (link.getAttribute('href') === `#${sectionId}`) {
            link.classList.add('active');
          }
        });
      }
    });
  });
}

/* --------------------------------------------------------------------------
   4. Video Player & Interactive Chapter Seeking
   -------------------------------------------------------------------------- */
function initVideoPlayerControls() {
  const video = document.getElementById('code-review-video');
  const chapterButtons = document.querySelectorAll('.chapter-btn');

  if (!video || !chapterButtons.length) return;

  chapterButtons.forEach(btn => {
    btn.addEventListener('click', () => {
      const seekTime = parseFloat(btn.getAttribute('data-time'));
      if (!isNaN(seekTime)) {
        video.currentTime = seekTime;
        video.play().catch(e => console.log('Autoplay blocked:', e));
        
        // Scroll video into view smoothly if needed
        video.scrollIntoView({ behavior: 'smooth', block: 'center' });
        
        // Update active chapter state
        chapterButtons.forEach(b => b.classList.remove('active'));
        btn.classList.add('active');
      }
    });
  });

  // Track playback time and automatically highlight active chapter
  video.addEventListener('timeupdate', () => {
    const current = video.currentTime;
    let currentChapter = null;

    chapterButtons.forEach(btn => {
      const chapterTime = parseFloat(btn.getAttribute('data-time'));
      if (current >= chapterTime) {
        currentChapter = btn;
      }
    });

    if (currentChapter) {
      chapterButtons.forEach(b => b.classList.remove('active'));
      currentChapter.classList.add('active');
    }
  });
}

/* --------------------------------------------------------------------------
   5. Interactive Tab Switchers (Artifacts & Deep Dives)
   -------------------------------------------------------------------------- */
function initTabSwitchers() {
  document.querySelectorAll('.tab-container').forEach(container => {
    const tabBtns = container.querySelectorAll('.tab-btn');
    const tabPanes = container.querySelectorAll('.tab-pane');

    tabBtns.forEach(btn => {
      btn.addEventListener('click', () => {
        const targetTab = btn.getAttribute('data-tab');

        // Remove active state on siblings
        tabBtns.forEach(b => b.classList.remove('active'));
        tabPanes.forEach(p => p.classList.remove('active'));

        // Activate selected tab
        btn.classList.add('active');
        const activePane = container.querySelector(`.tab-pane[data-pane="${targetTab}"]`);
        if (activePane) {
          activePane.classList.add('active');
        }
      });
    });
  });
}

/* --------------------------------------------------------------------------
   6. Code Snippet Copy to Clipboard
   -------------------------------------------------------------------------- */
function initCodeCopyButtons() {
  document.querySelectorAll('.copy-code-btn').forEach(button => {
    button.addEventListener('click', () => {
      const targetId = button.getAttribute('data-copy-target');
      let textToCopy = '';

      if (targetId) {
        const targetEl = document.getElementById(targetId);
        if (targetEl) textToCopy = targetEl.innerText;
      } else {
        const codeBlock = button.closest('.code-viewer-container').querySelector('code, pre');
        if (codeBlock) textToCopy = codeBlock.innerText;
      }

      if (textToCopy) {
        navigator.clipboard.writeText(textToCopy).then(() => {
          const originalText = button.textContent;
          button.textContent = '✓ Copied!';
          button.style.borderColor = 'var(--accent-green)';
          button.style.color = 'var(--accent-green)';

          setTimeout(() => {
            button.textContent = originalText;
            button.style.borderColor = '';
            button.style.color = '';
          }, 2000);
        }).catch(err => {
          console.error('Copy failed: ', err);
        });
      }
    });
  });
}

/* --------------------------------------------------------------------------
   7. Outcomes Alignment Matrix Filter & Keyword Search
   -------------------------------------------------------------------------- */
function initOutcomesFilter() {
  const filterBtns = document.querySelectorAll('.matrix-filter-btn');
  const searchInput = document.getElementById('outcome-search-input');
  const outcomeCards = document.querySelectorAll('.outcome-full-card');

  if (!outcomeCards.length) return;

  function filterCards() {
    const activeFilterBtn = document.querySelector('.matrix-filter-btn.active');
    const selectedFilter = activeFilterBtn ? activeFilterBtn.getAttribute('data-filter') : 'all';
    const searchQuery = searchInput ? searchInput.value.toLowerCase().trim() : '';

    outcomeCards.forEach(card => {
      const outcomeType = card.getAttribute('data-outcome'); // e.g. outcome-1, outcome-2
      const cardText = card.innerText.toLowerCase();

      const matchesFilter = (selectedFilter === 'all' || outcomeType === selectedFilter);
      const matchesSearch = (!searchQuery || cardText.includes(searchQuery));

      if (matchesFilter && matchesSearch) {
        card.style.display = 'block';
      } else {
        card.style.display = 'none';
      }
    });
  }

  filterBtns.forEach(btn => {
    btn.addEventListener('click', () => {
      filterBtns.forEach(b => b.classList.remove('active'));
      btn.classList.add('active');
      filterCards();
    });
  });

  if (searchInput) {
    searchInput.addEventListener('input', filterCards);
  }
}
