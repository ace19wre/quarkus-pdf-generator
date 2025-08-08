const baseApiUrl = 'http://localhost:8080/timetable';

const timetableForm = document.getElementById('timetableForm');
const singlePdfFrame = document.getElementById('singlePdfFrame');

const loadAllBtn = document.getElementById('loadAllBtn');
const allPdfFrame = document.getElementById('allPdfFrame');
const loader = document.getElementById('loader');

timetableForm.addEventListener('submit', async (e) => {
    e.preventDefault();

    const idValue = document.getElementById('timetableId').value.trim();

    if (!idValue || Number(idValue) < 1) {
        alert('Please enter a valid timetable ID (number ≥ 1).');
        return;
    }

    const pdfUrl = `${baseApiUrl}/${encodeURIComponent(idValue)}/pdf`;

    try {
        loader.style.display = 'block';
        allPdfFrame.style.display = 'none';
        singlePdfFrame.style.display = 'none';

        const response = await fetch(pdfUrl, { headers: { Accept: 'application/pdf' } });

        if (response.ok) {
            const blob = await response.blob();
            const blobUrl = URL.createObjectURL(blob);

            singlePdfFrame.src = blobUrl;
            singlePdfFrame.style.display = 'block';
        } else if (response.status === 404) {
            alert(`Timetable with ID ${idValue} not found.`);
        } else {
            alert(`Error fetching timetable PDF: HTTP ${response.status}`);
        }
    } catch (error) {
        alert(`Failed to fetch timetable PDF: ${error.message}`);
    } finally {
        loader.style.display = 'none';
    }
});

loadAllBtn.addEventListener('click', () => {
    loader.style.display = 'block';
    allPdfFrame.style.display = 'none';
    singlePdfFrame.style.display = 'none';

    const allPdfUrl = `${baseApiUrl}/pdf-stream/all`;

    fetch(allPdfUrl, { headers: { Accept: 'application/pdf' } })
        .then((response) => {
            if (!response.ok) {
                throw new Error(`HTTP error ${response.status}`);
            }
            return response.blob();
        })
        .then((blob) => {
            const blobUrl = URL.createObjectURL(blob);
            allPdfFrame.src = blobUrl;
            allPdfFrame.style.display = 'block';
        })
        .catch((error) => {
            alert('Failed to load All Timetables PDF: ' + error.message);
        })
        .finally(() => {
            loader.style.display = 'none';
        });
});
