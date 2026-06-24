import { apiGet, apiPatch } from "./client";

export interface ChecklistItem {
  id: number;
  itemName: string;
  checked: boolean;
  sortOrder: number;
}

export async function getChecklist(): Promise<ChecklistItem[]> {
  return apiGet("/checklist");
}

export async function toggleChecklistItem(itemId: number): Promise<ChecklistItem> {
  return apiPatch(`/checklist/${itemId}/toggle`);
}
