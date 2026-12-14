const music = document.getElementById('bg-music');
const hint = document.getElementById('hint');
let musicStarted = false;
let popupCount = 0;
const maxPopups = 15; // Safety limit to prevent lag

document.addEventListener('click', function(e) {
    // Ignore clicks on the red close buttons
    if (e.target.classList.contains('close-btn')) return;

    // Start the background music on the very first tap
    if (!musicStarted && music) {
        music.play().catch(err => console.log("Audio blocked:", err));
        musicStarted = true;
        if (hint) hint.style.display = 'none';
    }

    // Spawn a safe bouncing pop-up up to the safety limit
    if (popupCount < maxPopups) {
        createBouncingPopup();
    }
});

function createBouncingPopup() {
    popupCount++;

    const box = document.createElement('div');
    box.className = 'popup-box';
    box.innerHTML = `
        <div class="popup-header">
            <span>Window #${popupCount}</span>
            <button class="close-btn">X</button>
        </div>
        <div class="popup-content">Hello there! ☺</div>
    `;
    document.body.appendChild(box);

    // Make the close button work
    box.querySelector('.close-btn').addEventListener('click', function() {
        box.remove();
        popupCount--;
    });

    // Random starting coordinates inside the screen
    let x = Math.random() * (window.innerWidth - 250);
    let y = Math.random() * (window.innerHeight - 150);
    let dx = (Math.random() > 0.5 ? 1 : -1) * 3;
    let dy = (Math.random() > 0.5 ? 1 : -1) * 3;

    function move() {
        if (!document.body.contains(box)) return;

        x += dx;
        y += dy;

        if (x <= 0 || x + box.offsetWidth >= window.innerWidth) {
            dx = -dx;
        }
        if (y <= 0 || y + box.offsetHeight >= window.innerHeight) {
            dy = -dy;
        }

        box.style.left = x + 'px';
        box.style.top = y + 'px';

        requestAnimationFrame(move);
    }

    move();
}