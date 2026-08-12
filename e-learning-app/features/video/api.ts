export type Video = {
  id: number;
  slug: string;
  title: string;
  duration: string;
  youtubeId: string;
  isPublic: boolean;
  courseSlug: string | null;
};

export type VideoPage = {
  content: Video[];
  totalElements: number;
  totalPages: number;
  number: number;
  size: number;
};

const bffBaseUrl = (process.env.NEXT_PUBLIC_BFF_BASE_URL ?? "").replace(
  /\/$/,
  "",
);

async function fetchFromBff<T>(path: string, signal?: AbortSignal): Promise<T> {
  const response = await fetch(`${bffBaseUrl}${path}`, {
    cache: "no-store",
    credentials: "include",
    headers: { Accept: "application/json" },
    signal,
  });

  if (!response.ok) {
    throw new Error(`BFF request failed with status ${response.status}.`);
  }

  return response.json() as Promise<T>;
}

export function getVideos(signal?: AbortSignal): Promise<VideoPage> {
  return fetchFromBff<VideoPage>("/api/v1/videos?page=0&size=10", signal);
}

export function getVideoBySlug(
  slug: string,
  signal?: AbortSignal,
): Promise<Video> {
  return fetchFromBff<Video>(
    `/api/v1/videos/${encodeURIComponent(slug)}`,
    signal,
  );
}
