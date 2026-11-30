const assert = require('node:assert/strict');
const { readFileSync } = require('node:fs');
const { join } = require('node:path');

const sourcePath = join(
  __dirname,
  '../app/src/main/java/com/walktape/app/ui/screens/library/DetailScreens.kt',
);
const source = readFileSync(sourcePath, 'utf8');
const artistScreen = source.match(/^fun ArtistDetailScreen\([\s\S]*?^\}/m);
assert.ok(artistScreen, 'ArtistDetailScreen could not be found. Check the probe against the current source.');

const expectedActions = [
  { label: 'Riproduci artista', resource: /\bR\.string\.artist_play\b/ },
  { label: 'Riproduci a caso', resource: /\bR\.string\.artist_play_shuffle\b/ },
];
const missingActions = expectedActions.filter(({ resource }) => !resource.test(artistScreen[0]));

if (missingActions.length > 0) {
  const labels = missingActions.map(({ label }) => label).join(' and ');
  throw new Error(`UX01-T05 FAIL: ArtistDetailScreen is missing ${labels}.`);
}

console.log('UX01-T05 PASS: ArtistDetailScreen references both artist playback action labels.');
