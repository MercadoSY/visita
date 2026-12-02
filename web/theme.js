(function () {
    const STORAGE_KEY = 'visita-theme';
    const root = document.documentElement;

    function getSavedTheme() {
        try {
            return localStorage.getItem(STORAGE_KEY) === 'light' ? 'light' : 'dark';
        } catch {
            return 'dark';
        }
    }

    function applyTheme(theme) {
        if (theme === 'light') {
            root.setAttribute('data-theme', 'light');
        } else {
            root.removeAttribute('data-theme');
        }
    }

    // Apply before first paint so saved light mode doesn't flash dark
    let currentTheme = getSavedTheme();
    applyTheme(currentTheme);

    document.addEventListener('DOMContentLoaded', () => {
        const toggleBtn = document.getElementById('theme-toggle');
        if (!toggleBtn) return;

        const iconUse = toggleBtn.querySelector('use');

        function syncToggleUI(theme) {
            const isLight = theme === 'light';
            const label = isLight ? 'Switch to dark mode' : 'Switch to light mode';

            toggleBtn.setAttribute('aria-label', label);
            toggleBtn.setAttribute('title', label);
            toggleBtn.setAttribute('aria-pressed', String(isLight));

            if (iconUse) {
                iconUse.setAttribute('href', `web/sprite.svg#${isLight ? 'moon' : 'sun'}`);
            }
        }

        syncToggleUI(currentTheme);

        toggleBtn.addEventListener('click', () => {
            currentTheme = currentTheme === 'light' ? 'dark' : 'light';
            applyTheme(currentTheme);
            syncToggleUI(currentTheme);

            try {
                localStorage.setItem(STORAGE_KEY, currentTheme);
            } catch {
                // Ignore storage errors in restricted browsing modes
            }
        });
    });
})();