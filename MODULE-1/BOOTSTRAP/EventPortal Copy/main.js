/*
 * Urban Connect Hub - Community Event Portal
 * Main Application Script
 */

(function () {
  "use strict";

  // ----------------------------------------------------------------
  // 1. Console welcome + alert on load
  // ----------------------------------------------------------------
  console.log("%c=== Urban Connect Hub Loaded ===", "font-size:18px;font-weight:bold;color:#2a9d8f");
  console.info("Welcome to the community event portal — grab your spot!");
  window.alert("Welcome to Urban Connect Hub! Discover events near you.");

  // ----------------------------------------------------------------
  // 2. Event class
  // ----------------------------------------------------------------
  class Event {
    constructor(id, name, date, venue, type, price, img, description) {
      this.id = id;
      this.name = name;
      this.date = date;
      this.venue = venue;
      this.type = type;
      this.price = price;
      this.img = img;
      this.description = description;
      this.registered = 0;
      this.maxCapacity = Math.floor(Math.random() * 80) + 20;
    }
  }

  // ----------------------------------------------------------------
  // 3. Prototype method — capacity check
  // ----------------------------------------------------------------
  Event.prototype.checkCapacity = function () {
    return this.registered < this.maxCapacity;
  };

  // ----------------------------------------------------------------
  // 4. Async mock data loader
  // ----------------------------------------------------------------
  async function fetchMockEventData() {
    const events = [
      new Event(
        1,
        "Downtown Art Walk",
        "2026-06-15",
        "City Gallery, Main St",
        "Art",
        0,
        "https://picsum.photos/id/783/600/400",
        "A self-guided tour through downtown murals and galleries."
      ),
      new Event(
        2,
        "Jazz Under the Stars",
        "2026-07-04",
        "Riverside Amphitheatre",
        "Music",
        25,
        "https://picsum.photos/id/790/600/400",
        "Evening jazz performances under the open sky."
      ),
      new Event(
        3,
        "Tech Meetup: AI Futures",
        "2026-06-28",
        "Innovation Lab, 5th Floor",
        "Technology",
        10,
        "https://picsum.photos/id/837/600/400",
        "Talks and demos on the latest in artificial intelligence."
      ),
      new Event(
        4,
        "Saturday Market",
        "2026-06-22",
        "Central Plaza",
        "Food",
        0,
        "https://picsum.photos/id/1024/600/400",
        "Local farmers, bakers, and craft food vendors."
      ),
      new Event(
        5,
        "Yoga in the Park",
        "2026-07-10",
        "Sunset Park, East Meadow",
        "Health",
        0,
        "https://picsum.photos/id/1025/600/400",
        "Morning yoga session for all fitness levels."
      ),
      new Event(
        6,
        "Film Night: Sci-Fi Marathon",
        "2026-08-01",
        "Community Cinema, Room B",
        "Art",
        15,
        "https://picsum.photos/id/1069/600/400",
        "A triple-feature of cult sci-fi classics."
      ),
    ];

    try {
      const resp = await fetch("https://jsonplaceholder.typicode.com/posts?_limit=1");
      if (!resp.ok) throw new Error("Demo fetch failed — using local data");
      const json = await resp.json();
      console.log("Demo API ping successful, post id:", json[0]?.id);
    } catch (err) {
      console.warn("Mock data fallback:", err.message);
    }
    return events;
  }

  // ----------------------------------------------------------------
  // 5a. Closure — registration counter per event type
  // ----------------------------------------------------------------
  const registrationTracker = (function () {
    const counts = {};
    return {
      increment(type) {
        counts[type] = (counts[type] || 0) + 1;
        console.log(`Registrations for "${type}": ${counts[type]}`);
      },
      getCount(type) {
        return counts[type] || 0;
      },
      getAll() {
        return { ...counts };
      },
    };
  })();

  // ----------------------------------------------------------------
  // 5b. Filtering / mapping helpers
  // ----------------------------------------------------------------
  let activeCategory = "All";

  function filterByCategory(events, category) {
    if (category === "All") return events;
    return events.filter((ev) => ev.type === category);
  }

  function filterByAvailability(events, onlyAvailable) {
    if (!onlyAvailable) return events;
    return events.filter((ev) => ev.checkCapacity());
  }

  function transformEventCards(events) {
    return events.map(
      (ev) => `
        <div class="event-card" data-id="${ev.id}" data-type="${ev.type}"
             style="display:none; border:1px solid #ddd; border-radius:12px; overflow:hidden;
                    background:#fff; box-shadow:0 2px 8px rgba(0,0,0,0.08);">
          <img src="${ev.img}" alt="${ev.name}" style="width:100%; height:200px; object-fit:cover;" />
          <div style="padding:16px;">
            <h3 style="margin:0 0 6px;">${ev.name}</h3>
            <p style="margin:4px 0; color:#555;">${ev.date} &middot; ${ev.venue}</p>
            <span class="badge badge-${ev.type.toLowerCase()}">${ev.type}</span>
            <p style="margin:8px 0; font-weight:bold;">${ev.price === 0 ? "Free" : "$" + ev.price}</p>
            <p style="font-size:0.9em; color:#666;">${ev.description}</p>
            <button class="btn-detail" data-id="${ev.id}"
                    style="background:#2a9d8f; color:#fff; border:0; padding:8px 18px; border-radius:6px; cursor:pointer;">
              Details
            </button>
          </div>
        </div>
      `
    );
  }

  // ----------------------------------------------------------------
  // 6. Render cards with forEach
  // ----------------------------------------------------------------
  function renderEventCards(events) {
    const container = document.getElementById("event-grid");
    if (!container) return;
    container.innerHTML = "";
    const htmlPieces = transformEventCards(events);
    htmlPieces.forEach((html) => container.insertAdjacentHTML("beforeend", html));

    document.querySelectorAll(".event-card").forEach((card) => {
      $(card).fadeIn(400);
    });

    attachDetailListeners();
  }

  // ----------------------------------------------------------------
  // 7. DOM — detail modal
  // ----------------------------------------------------------------
  function openEventDetails(eventId) {
    const ev = window._allEvents.find((e) => e.id === Number(eventId));
    if (!ev) return;
    const overlay = document.createElement("div");
    overlay.className = "modal-overlay";
    overlay.id = "detail-modal";
    overlay.style.cssText =
      "position:fixed; inset:0; background:rgba(0,0,0,0.6); display:flex; align-items:center; justify-content:center; z-index:999;";

    const modal = document.createElement("div");
    modal.style.cssText =
      "background:#fff; max-width:520px; width:90%; border-radius:16px; padding:24px; position:relative; max-height:90vh; overflow-y:auto;";

    modal.innerHTML = `
      <button id="modal-close" style="position:absolute; right:16px; top:12px; border:0; background:transparent; font-size:24px; cursor:pointer;">&times;</button>
      <img src="${ev.img}" alt="${ev.name}" style="width:100%; height:200px; object-fit:cover; border-radius:8px;" />
      <h2 style="margin:12px 0 4px;">${ev.name}</h2>
      <p style="color:#555; margin:4px 0;">${ev.date} &middot; ${ev.venue}</p>
      <span class="badge badge-${ev.type.toLowerCase()}">${ev.type}</span>
      <p style="margin:12px 0;"><strong>Price:</strong> ${ev.price === 0 ? "Free" : "$" + ev.price}</p>
      <p style="color:#444;">${ev.description}</p>
      <p style="color:#888; font-size:0.9em;">
        Capacity: ${ev.registered} / ${ev.maxCapacity}
        ${ev.checkCapacity() ? '<span style="color:#2a9d8f;">&check; Spots available</span>' : '<span style="color:#e76f51;">&cross; Full</span>'}
      </p>
      <button id="scroll-to-reg" style="background:#264653; color:#fff; border:0; padding:10px 20px; border-radius:8px; cursor:pointer; margin-top:8px;">
        Register Now
      </button>
    `;

    overlay.appendChild(modal);
    document.body.appendChild(overlay);

    document.getElementById("modal-close").addEventListener("click", closeModal);
    overlay.addEventListener("click", (e) => {
      if (e.target === overlay) closeModal();
    });
    document.getElementById("scroll-to-reg").addEventListener("click", () => {
      closeModal();
      scrollToRegistration();
    });
  }

  function closeModal() {
    const overlay = document.getElementById("detail-modal");
    if (overlay) overlay.remove();
  }

  function scrollToRegistration() {
    const form = document.getElementById("registration-form");
    if (form) form.scrollIntoView({ behavior: "smooth", block: "center" });
  }

  function attachDetailListeners() {
    document.querySelectorAll(".btn-detail").forEach((btn) => {
      btn.removeEventListener("click", detailHandler);
      btn.addEventListener("click", detailHandler);
    });
  }

  function detailHandler(e) {
    openEventDetails(e.currentTarget.getAttribute("data-id"));
  }

  // ----------------------------------------------------------------
  // 8-10. Form handling with registration
  // ----------------------------------------------------------------
  let formDirty = false;

  function feeFromType(type) {
    const map = {
      Art: 0,
      Music: 25,
      Technology: 10,
      Food: 0,
      Health: 0,
    };
    return map[type] !== undefined ? map[type] : 5;
  }

  function validatePhone(phone) {
    return /^\+?[1-9]\d{6,14}$/.test(phone);
  }

  function setupForm() {
    const form = document.getElementById("registration-form");
    if (!form) return;

    const typeSelect = document.getElementById("reg-type");
    const feeDisplay = document.getElementById("fee-display");
    const phoneInput = document.getElementById("reg-phone");
    const phoneError = document.getElementById("phone-error");
    const charCounter = document.getElementById("char-count");
    const commentArea = document.getElementById("reg-comment");

    // Fee from type
    if (typeSelect && feeDisplay) {
      typeSelect.addEventListener("change", function () {
        const fee = feeFromType(this.value);
        feeDisplay.textContent = fee === 0 ? "Free" : "$" + fee;
      });
      typeSelect.dispatchEvent(new Event("change"));
    }

    // Phone validation
    if (phoneInput && phoneError) {
      phoneInput.addEventListener("blur", function () {
        if (this.value && !validatePhone(this.value)) {
          phoneError.textContent = "Enter a valid phone number (e.g. +1234567890).";
        } else {
          phoneError.textContent = "";
        }
      });
    }

    // Character counter
    if (commentArea && charCounter) {
      commentArea.addEventListener("keyup", function () {
        const len = this.value.length;
        charCounter.textContent = len + " / 200";
        if (len > 200) this.value = this.value.slice(0, 200);
      });
    }

    // Dirty tracking
    form.querySelectorAll("input, textarea, select").forEach((el) => {
      el.addEventListener("change", () => {
        formDirty = true;
        saveDraftToSession();
      });
      el.addEventListener("input", () => {
        formDirty = true;
        saveDraftToSession();
      });
    });

    // Submit
    form.addEventListener("submit", registerUser);

    // Load draft
    loadDraftFromSession();
  }

  async function registerUser(e) {
    e.preventDefault();
    const form = e.target;
    const name = form.querySelector("#reg-name").value.trim();
    const email = form.querySelector("#reg-email").value.trim();
    const phone = form.querySelector("#reg-phone").value.trim();
    const type = form.querySelector("#reg-type").value;
    const comment = form.querySelector("#reg-comment").value.trim();

    if (!name || !email || !phone) {
      alert("Please fill in name, email, and phone.");
      return;
    }
    if (!validatePhone(phone)) {
      alert("Phone number does not look valid.");
      return;
    }

    const fee = feeFromType(type);

    registrationTracker.increment(type);

    const payload = {
      name,
      email,
      phone,
      eventType: type,
      fee,
      comment,
    };

    try {
      const resp = await fetch("https://jsonplaceholder.typicode.com/posts", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });
      if (!resp.ok) throw new Error("Server responded with " + resp.status);
      const result = await resp.json();
      console.log("Registration saved (mock):", result);
      alert("Registration submitted! Your reference ID is " + result.id);
      form.reset();
      formDirty = false;
      sessionStorage.removeItem("urbanConnectDraft");
      const cc = document.getElementById("char-count");
      if (cc) cc.textContent = "0 / 200";
    } catch (err) {
      console.error("Submit error:", err);
      alert("Oops! Something went wrong. Please try again later.");
    }
  }

  // ----------------------------------------------------------------
  // 11. SessionStorage draft
  // ----------------------------------------------------------------
  function saveDraftToSession() {
    const form = document.getElementById("registration-form");
    if (!form) return;
    const draft = {
      name: form.querySelector("#reg-name")?.value || "",
      email: form.querySelector("#reg-email")?.value || "",
      phone: form.querySelector("#reg-phone")?.value || "",
      type: form.querySelector("#reg-type")?.value || "Art",
      comment: form.querySelector("#reg-comment")?.value || "",
    };
    try {
      sessionStorage.setItem("urbanConnectDraft", JSON.stringify(draft));
    } catch (_) {}
  }

  function loadDraftFromSession() {
    try {
      const raw = sessionStorage.getItem("urbanConnectDraft");
      if (!raw) return;
      const draft = JSON.parse(raw);
      const f = document.getElementById("registration-form");
      if (!f) return;
      const setName = (id, val) => {
        const el = f.querySelector(id);
        if (el) el.value = val;
      };
      setName("#reg-name", draft.name || "");
      setName("#reg-email", draft.email || "");
      setName("#reg-phone", draft.phone || "");
      setName("#reg-type", draft.type || "Art");
      setName("#reg-comment", draft.comment || "");
      const cc = document.getElementById("char-count");
      if (cc && draft.comment) cc.textContent = draft.comment.length + " / 200";
      if (draft.name || draft.email) formDirty = true;
    } catch (_) {}
  }

  // ----------------------------------------------------------------
  // 12. LocalStorage — preferred category
  // ----------------------------------------------------------------
  function saveCategoryPref(category) {
    try {
      localStorage.setItem("urbanConnectCategory", category);
    } catch (_) {}
  }

  function loadCategoryPref() {
    try {
      return localStorage.getItem("urbanConnectCategory") || "All";
    } catch (_) {
      return "All";
    }
  }

  // ----------------------------------------------------------------
  // 13. Geolocation
  // ----------------------------------------------------------------
  function findNearbyLocation() {
    const output = document.getElementById("geo-result");
    if (!output) return;
    output.textContent = "Locating you…";

    if (!navigator.geolocation) {
      output.textContent = "Geolocation is not supported by your browser.";
      return;
    }

    navigator.geolocation.getCurrentPosition(
      (pos) => {
        const { latitude, longitude } = pos.coords;
        output.innerHTML = `You are near <strong>${latitude.toFixed(4)}, ${longitude.toFixed(4)}</strong>. Check our events in your area!`;
      },
      (err) => {
        switch (err.code) {
          case err.PERMISSION_DENIED:
            output.textContent = "Location access denied. Please enable it in your browser settings.";
            break;
          case err.POSITION_UNAVAILABLE:
            output.textContent = "Location info is unavailable right now.";
            break;
          case err.TIMEOUT:
            output.textContent = "Location request timed out. Try again.";
            break;
          default:
            output.textContent = "An unknown error occurred while fetching location.";
        }
      },
      { enableHighAccuracy: false, timeout: 8000, maximumAge: 60000 }
    );
  }

  // ----------------------------------------------------------------
  // 14. Search
  // ----------------------------------------------------------------
  function setupSearch() {
    const input = document.getElementById("search-input");
    if (!input) return;
    input.addEventListener("keyup", function () {
      const q = this.value.toLowerCase().trim();
      const cards = document.querySelectorAll(".event-card");
      cards.forEach((card) => {
        const title = card.querySelector("h3")?.textContent?.toLowerCase() || "";
        card.style.display = title.includes(q) ? "block" : "none";
      });
    });
  }

  // ----------------------------------------------------------------
  // 15. Enlarge image (double-click gallery)
  // ----------------------------------------------------------------
  function setupImageEnlarge() {
    document.querySelectorAll(".event-card img").forEach((img) => {
      img.addEventListener("dblclick", function () {
        const full = document.createElement("div");
        full.className = "img-enlarged-overlay";
        full.style.cssText =
          "position:fixed; inset:0; background:rgba(0,0,0,0.85); display:flex; align-items:center; justify-content:center; z-index:1000; cursor:pointer;";
        const bigImg = document.createElement("img");
        bigImg.src = this.src;
        bigImg.style.cssText = "max-width:90%; max-height:90%; border-radius:12px; box-shadow:0 4px 30px rgba(0,0,0,0.5);";
        full.appendChild(bigImg);
        full.addEventListener("click", () => full.remove());
        document.body.appendChild(full);
      });
    });
  }

  // ----------------------------------------------------------------
  // 16. Video oncanplay
  // ----------------------------------------------------------------
  function setupVideoHandler() {
    const vid = document.getElementById("promo-video");
    if (!vid) return;
    vid.addEventListener("canplay", function () {
      console.log("Promo video is ready to play.");
      const caption = document.getElementById("video-status");
      if (caption) caption.textContent = "Video loaded — press play!";
    });
  }

  // ----------------------------------------------------------------
  // 17. beforeunload
  // ----------------------------------------------------------------
  window.addEventListener("beforeunload", function (e) {
    if (formDirty) {
      e.preventDefault();
      e.returnValue = "You have unsaved form data. Are you sure you want to leave?";
    }
  });

  // ----------------------------------------------------------------
  // 18. jQuery helpers
  // ----------------------------------------------------------------
  function setupJQuery() {
    // Filter click with fade
    $(".filter-btn").on("click", function () {
      const cat = $(this).data("category");
      if (!cat) return;
      activeCategory = cat;
      saveCategoryPref(cat);
      applyFilters();
    });
    // Registration button click
    $("#scroll-to-reg").on("click", function () {
      scrollToRegistration();
    });
  }

  // ----------------------------------------------------------------
  // Filter application
  // ----------------------------------------------------------------
  function applyFilters() {
    const filtered = filterByCategory(window._allEvents, activeCategory);
    renderEventCards(filtered);
    setTimeout(setupImageEnlarge, 100);
  }

  // ----------------------------------------------------------------
  // 19. Boot
  // ----------------------------------------------------------------
  async function bootApp() {
    window._allEvents = await fetchMockEventData();

    // Restore category pref
    const savedCat = loadCategoryPref();
    activeCategory = savedCat;
    const activeBtn = document.querySelector(`.filter-btn[data-category="${savedCat}"]`);
    if (activeBtn) $(activeBtn).addClass("active");

    renderEventCards(window._allEvents);
    setupForm();
    setupSearch();
    setupVideoHandler();
    setupJQuery();

    // Geo button
    const geoBtn = document.getElementById("geo-locate-btn");
    if (geoBtn) geoBtn.addEventListener("click", findNearbyLocation);
  }

  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", bootApp);
  } else {
    bootApp();
  }
})();
