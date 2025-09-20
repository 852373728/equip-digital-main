<template>
  <div>
    <div class="divTable">
      <div class="divTableBody">
        <div v-for="row in $utils.numberUtils.numberToArray(rows)" :key="row" class="divTableRow" :value="row">
          <div
            v-for="col in $utils.numberUtils.numberToArray(columns)"
            ref="cellRefs"
            :key="col"
            class="divTableCell"
            :class="{
              active: activeCache[getCoords(row, col)],
              'multi-selected': multiSelectedCache[getCoords(row, col)]
            }"
            @click="handleCellClick(row, col)"
            @dblclick="handleCellDblclick(row, col)"
            @mouseover="handleCellMouseover(row, col)"
          ></div>
        </div>
      </div>
    </div>
  </div>
</template>
<script>
export default {
  label: '仓库'
}
</script>
<script setup>
const rows = ref(30)
const columns = ref(30)
const cellRefs = ref([])
const activeCache = reactive({})
const multiSelectedCache = reactive({})
const multiSelected = ref(false)
const currentCoords = reactive({
  start: null,
  end: null
})

function getCoords(row, col) {
  return `[${row}, ${col}]`
}

function handleCellClick(row, col) {
  if (multiSelected.value) {
    for (const prop of Object.getOwnPropertyNames(multiSelectedCache)) {
      activeCache[prop] = !activeCache[prop]
    }
    $utils.clearObject(multiSelectedCache)
    multiSelected.value = false
  } /* else {
    activeCache[`[${row}, ${col}]`] = !activeCache[`[${row}, ${col}]`];
  }*/
}

function handleCellDblclick(row, col) {
  multiSelected.value = !multiSelected.value
  if (multiSelected.value) {
    currentCoords.start = getCoords(row, col)
  }
  console.log('dblclick')
}

function handleCellMouseover(row, col) {
  if (!multiSelected.value) {
    return
  }
  currentCoords.end = getCoords(row, col)
  $utils.clearObject(multiSelectedCache)
  setMultiSelectedCache()
}

function setMultiSelectedCache() {
  const startCoords = JSON.parse(currentCoords.start)
  const endCoords = JSON.parse(currentCoords.end)
  console.log(startCoords, endCoords)
  for (let i = startCoords[0]; i <= endCoords[0]; i++) {
    for (let j = startCoords[1]; j <= endCoords[1]; j++) {
      multiSelectedCache[getCoords(i, j)] = true
    }
  }
}
</script>
<style scoped lang="scss">
$hover_highlight_color: #c0c3fa;
$active_highlight_color: #ffa7a7;
$border_color: #000;
.divTable {
  display: table;
}
.divTableRow {
  display: table-row;
}
.divTableCell,
.divTableHead {
  display: table-cell;
  padding: 3px 10px;
  border: 1px solid #999;
}
.divTableHeading {
  display: table-header-group;
  background-color: #eee;
  font-weight: bold;
}
.divTableFoot {
  display: table-footer-group;
  background-color: #eee;
  font-weight: bold;
}
.divTableBody {
  display: table-row-group;
}
.divTableCell {
  width: 50px;
  height: 50px;
  &:hover {
    background-color: $hover_highlight_color;
  }
  &.active {
    background-color: $active_highlight_color;
    &:hover {
      background-color: $hover_highlight_color;
    }
  }
  &.multi-selected {
    background-color: $hover_highlight_color;
  }
}
</style>
